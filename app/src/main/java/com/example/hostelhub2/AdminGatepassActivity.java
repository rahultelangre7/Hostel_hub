package com.example.hostelhub2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class AdminGatepassActivity extends AppCompatActivity {

    LinearLayout adminContainer;
    String FETCH_URL = "http://192.168.25.205:80/HostelAPI/fetchgatepass.php"; // replace with actual URL
    String STORE_URL = "http://192.168.25.205:80/HostelAPI/storingdata.php";  // same storing.php used to update

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_gatepass);

        adminContainer = findViewById(R.id.adminContainer);
        fetchGatePassData();
    }

    private void fetchGatePassData() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, FETCH_URL, null,
                response -> {
                    for (int i = 0; i < response.length(); i++) {
                        try {
                            JSONObject obj = response.getJSONObject(i);
                            createCard(obj);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                error -> Toast.makeText(this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }

    private void createCard(JSONObject obj) throws JSONException {
        LayoutInflater inflater = LayoutInflater.from(this);
        View card = inflater.inflate(R.layout.card_layout, null); // same as XML you posted

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView infoText = card.findViewById(R.id.infoText);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button allowBtn = card.findViewById(R.id.allowBtn);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button denyBtn = card.findViewById(R.id.denyBtn);

        String name = obj.getString("name");
        String enroll = obj.getString("enroll");
        String reason = obj.getString("reason");
        String leavedate = obj.getString("leavedate");
        String returndate = obj.getString("returndate");
        String status = obj.optString("status", "Pending");

        infoText.setText("Name: " + name + "\nEnroll: " + enroll +
                "\nLeave: " + leavedate + " to " + returndate +
                "\nReason: " + reason + "\nStatus: " + status);

        allowBtn.setOnClickListener(v -> updateStatus(enroll, "Allowed"));
        denyBtn.setOnClickListener(v -> updateStatus(enroll, "Denied"));

        adminContainer.addView(card);
    }

    private void updateStatus(String enroll, String status) {
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest postRequest = new StringRequest(Request.Method.POST, STORE_URL,
                response -> {
                    Toast.makeText(this, "Updated to: " + status, Toast.LENGTH_SHORT).show();
                    recreate(); // refresh screen
                },
                error -> Toast.makeText(this, "Update error: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("enroll", enroll);
                params.put("status", status); // we're only updating status here
                return params;
            }
        };
        queue.add(postRequest);
    }
}