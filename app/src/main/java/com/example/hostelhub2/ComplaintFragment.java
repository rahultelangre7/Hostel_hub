package com.example.hostelhub2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class ComplaintFragment extends Fragment {

    EditText nameEt, complaintEt, enrollEt;
    Button submitBtn, checkStatusBtn;
    TextView statusView;

    String URL = "http://10.36.243.33/HostelAPI/storingcomplaint.php";
    String FETCH_URL = "http://10.36.243.33/HostelAPI/fetch_complaint.php";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_complaint, container, false);

        nameEt = view.findViewById(R.id.name);
        complaintEt = view.findViewById(R.id.complaint);
        enrollEt = view.findViewById(R.id.enroll);
        statusView = view.findViewById(R.id.statusView);

        submitBtn = view.findViewById(R.id.submitBtn);
        checkStatusBtn = view.findViewById(R.id.checkStatusBtn);

        submitBtn.setOnClickListener(v -> submitComplaint());
        checkStatusBtn.setOnClickListener(v -> fetchComplaintStatus());

        return view;
    }

    private void submitComplaint() {
        StringRequest request = new StringRequest(Request.Method.POST, URL, response -> {
            Toast.makeText(requireActivity(), response, Toast.LENGTH_SHORT).show();
        }, error -> Toast.makeText(requireActivity(), error.toString(), Toast.LENGTH_SHORT).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> map = new HashMap<>();
                map.put("enroll", enrollEt.getText().toString());
                map.put("name", nameEt.getText().toString());
                map.put("complaint", complaintEt.getText().toString());
                return map;
            }
        };
        Volley.newRequestQueue(requireActivity()).add(request);
    }

    private void fetchComplaintStatus() {
        String enroll = enrollEt.getText().toString();
        StringRequest request = new StringRequest(Request.Method.GET, FETCH_URL + "?enroll=" + enroll, response -> {
            try {
                JSONArray array = new JSONArray(response);
                if (array.length() > 0) {
                    JSONObject obj = array.getJSONObject(array.length() - 1);
                    String status = obj.getString("status");

                    if (status.equalsIgnoreCase("Allow")) {
                        String decision = obj.getString("decision");
                        statusView.setText("Status: " + status + "\nDecision: " + decision);
                    } else {
                        statusView.setText("Status: " + status + "\nDecision: Not Available");
                    }
                } else {
                    statusView.setText("No Record Found");
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, error -> Toast.makeText(requireActivity(), error.toString(), Toast.LENGTH_SHORT).show());

        Volley.newRequestQueue(requireActivity()).add(request);
    }
}