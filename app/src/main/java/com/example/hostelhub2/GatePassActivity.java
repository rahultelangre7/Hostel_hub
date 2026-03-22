package com.example.hostelhub2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.LongDef;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class GatePassActivity extends AppCompatActivity {

        EditText nameEt, hostelEt, enrollEt, yearEt, reasonEt, leaveEt, returnEt;
        Button submitBtn, checkStatusBtn;
        TextView statusView;

        String URL = "http://10.36.243.33:80/HostelAPI/storestudentgatepass.php";
        String FETCH_URL = "http://10.36.243.33/HostelAPI/fetchgatepass.php";

        @SuppressLint("MissingInflatedId")
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_gate_pass);

            nameEt = findViewById(R.id.name);
            hostelEt = findViewById(R.id.hostel);
            enrollEt = findViewById(R.id.enroll);
            yearEt = findViewById(R.id.year);
            reasonEt = findViewById(R.id.reason);
            leaveEt = findViewById(R.id.leaveDate);
            returnEt = findViewById(R.id.returnDate);
            statusView = findViewById(R.id.statusView);

            submitBtn = findViewById(R.id.submitBtn);
            checkStatusBtn = findViewById(R.id.checkStatusBtn);

            submitBtn.setOnClickListener(v -> submitGatePass());
            checkStatusBtn.setOnClickListener(v -> fetchGatePassStatus());
        }

        private void submitGatePass() {
            StringRequest request = new StringRequest(Request.Method.POST, URL, response -> {
                Toast.makeText(this, response, Toast.LENGTH_SHORT).show();
            }, error -> Toast.makeText(this, error.toString(), Toast.LENGTH_SHORT).show()) {
                protected Map<String, String> getParams() {
                    Map<String, String> map = new HashMap<>();
                    map.put("name", nameEt.getText().toString());
                    map.put("hostel", hostelEt.getText().toString());
                    map.put("enroll", enrollEt.getText().toString());
                    map.put("year", yearEt.getText().toString());
                    map.put("reason", reasonEt.getText().toString());
                    map.put("leavedate", leaveEt.getText().toString());
                    map.put("returndate", returnEt.getText().toString());
                    return map;
                }
            };
            Volley.newRequestQueue(this).add(request);
        }

        private void fetchGatePassStatus() {

            String enroll = enrollEt.getText().toString();
            Toast.makeText(this, enroll, Toast.LENGTH_SHORT).show();




            StringRequest request = new StringRequest(Request.Method.GET, FETCH_URL + "?enroll=" + enroll, response -> {
                try {

                    JSONArray array = new JSONArray(response);

//

                    if (array.length() > 0) {
                        JSONObject obj = array.getJSONObject(array.length() - 1);
                        String status = obj.getString("status");
                        statusView.setText("Status: " + status);
                    } else {
                        statusView.setText("No Record Found");
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }, error -> Toast.makeText(this, error.toString(), Toast.LENGTH_SHORT).show());

            Volley.newRequestQueue(this).add(request);
        }
    }