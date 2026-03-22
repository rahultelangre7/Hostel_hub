package com.example.hostelhub2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class AdminComplaintFragment extends Fragment {

    LinearLayout complaintContainer;
    String FETCH_URL = "http://192.168.25.205:80/HostelAPI/fetch_complaint.php";
    String STORE_URL = "http://192.168.25.205:80/HostelAPI/storingcomplaint.php";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_complaint, container, false);
        complaintContainer = view.findViewById(R.id.complaintContainer);
        fetchComplaints();
        return view;
    }

    private void fetchComplaints() {
        RequestQueue queue = Volley.newRequestQueue(requireContext());

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, FETCH_URL, null,
                response -> {
                    complaintContainer.removeAllViews();
                    for (int i = 0; i < response.length(); i++) {
                        try {
                            JSONObject obj = response.getJSONObject(i);
                            addComplaintCard(obj);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                error -> Toast.makeText(requireContext(), "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }

    private void addComplaintCard(JSONObject obj) throws JSONException {
        LayoutInflater inflater = LayoutInflater.from(requireContext());
        View card = inflater.inflate(R.layout.fragment_admin_complaint, complaintContainer, false);

        TextView nameTv = card.findViewById(R.id.nameTv);
        TextView enrollTv = card.findViewById(R.id.enrollTv);
        TextView messageTv = card.findViewById(R.id.messageTv);
        Spinner statusSpinner = card.findViewById(R.id.statusSpinner);
        Spinner decisionSpinner = card.findViewById(R.id.decisionSpinner);
        Button updateBtn = card.findViewById(R.id.updateBtn);

        String name = obj.getString("name");
        String enroll = obj.getString("enroll");
        String complaint = obj.getString("complaint");
        String currentStatus = obj.optString("status", "Pending");
        String currentDecision = obj.optString("decision", "");

        nameTv.setText("Name: " + name);
        enrollTv.setText("Enrollment: " + enroll);
        messageTv.setText("Complaint: " + complaint);

        String[] statusOptions = {"Pending", "Allow", "Deny"};
        String[] decisionOptions = {"In Progress", "In Working", "Completed"};

        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, statusOptions);
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        statusSpinner.setAdapter(statusAdapter);
        statusSpinner.setSelection(getIndex(statusOptions, currentStatus));

        ArrayAdapter<String> decisionAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, decisionOptions);
        decisionAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        decisionSpinner.setAdapter(decisionAdapter);
        decisionSpinner.setSelection(getIndex(decisionOptions, currentDecision));
        decisionSpinner.setEnabled(currentStatus.equals("Allow"));

        statusSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedStatus = parent.getItemAtPosition(position).toString();
                decisionSpinner.setEnabled(selectedStatus.equals("Allow"));
            }

            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        updateBtn.setOnClickListener(v -> {
            String selectedStatus = statusSpinner.getSelectedItem().toString();
            String selectedDecision = decisionSpinner.isEnabled() ? decisionSpinner.getSelectedItem().toString() : "";
            updateComplaintStatus(enroll, selectedStatus, selectedDecision);
        });

        complaintContainer.addView(card);
    }

    private int getIndex(String[] array, String value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equalsIgnoreCase(value)) return i;
        }
        return 0;
    }

    private void updateComplaintStatus(String enroll, String status, String decision) {
        RequestQueue queue = Volley.newRequestQueue(requireContext());

        StringRequest request = new StringRequest(Request.Method.POST, STORE_URL,
                response -> {
                    Toast.makeText(requireContext(), "Updated", Toast.LENGTH_SHORT).show();
                    fetchComplaints();
                },
                error -> Toast.makeText(requireContext(), "Error updating: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        ) {
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("enroll", enroll);
                params.put("status", status);
                params.put("decision", decision);
                return params;
            }
        };

        queue.add(request);
    }
}