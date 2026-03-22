package com.example.hostelhub2;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.*;
import org.json.*;

import java.text.SimpleDateFormat;
import java.util.*;

import cz.msebera.android.httpclient.Header;

public class SavitriattendActivity extends AppCompatActivity {

    private static final String BASE_URL = "http://10.36.243.33/HostelAPI/";
    private static final String HOSTEL_NAME = "Savitri";

    TableLayout attendanceTable;
    TextView dateTextView;
    Button saveButton;
    String currentDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_savitri_attend);

        attendanceTable = findViewById(R.id.attendanceTable);
        dateTextView = findViewById(R.id.dateTextView);
        saveButton = findViewById(R.id.saveButton);

        currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        dateTextView.setText("Date: " + currentDate);

        fetchStudentData();

        saveButton.setOnClickListener(v -> saveAttendance());
    }

    private void fetchStudentData() {
        String url = BASE_URL + "fetchbyhostel.php?hostel=" + HOSTEL_NAME;

        new AsyncHttpClient().get(url, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                try {
                    JSONArray students = response.getJSONArray("students");

                    addHeader();

                    for (int i = 0; i < students.length(); i++) {
                        JSONObject s = students.getJSONObject(i);
                        addRow(s.getString("enroll"), s.getString("name"), s.getString("room"));
                    }

                } catch (Exception e) {
                    Toast.makeText(SavitriattendActivity.this, "Error", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void saveAttendance() {

        JSONArray jsonArray = new JSONArray();

        for (int i = 1; i < attendanceTable.getChildCount(); i++) {

            TableRow row = (TableRow) attendanceTable.getChildAt(i);

            TextView e = (TextView) row.getChildAt(0);
            TextView n = (TextView) row.getChildAt(1);
            TextView r = (TextView) row.getChildAt(2);
            RadioGroup rg = (RadioGroup) row.getChildAt(3);

            String status = "A";

            if (rg.getCheckedRadioButtonId() != -1) {
                RadioButton rb = row.findViewById(rg.getCheckedRadioButtonId());
                status = rb.getText().toString();
            }

            try {
                JSONObject obj = new JSONObject();

                obj.put("enroll", e.getText().toString());
                obj.put("name", n.getText().toString());
                obj.put("room", r.getText().toString());
                obj.put("status", status);
                obj.put("date", currentDate);

                jsonArray.put(obj);

            } catch (Exception ignored) {}
        }

        RequestParams params = new RequestParams();
        params.put("data", jsonArray.toString());

        new AsyncHttpClient().post(
                BASE_URL + "store_savitri_attendance.php",
                params,
                new JsonHttpResponseHandler() {

                    @Override
                    public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                        Toast.makeText(SavitriattendActivity.this, "Saved", Toast.LENGTH_SHORT).show();

                        // 🔥 JUMP TO SUMMARY
                        startActivity(new Intent(SavitriattendActivity.this, SavitriSummaryActivity.class));
                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                        Toast.makeText(SavitriattendActivity.this, "Failed", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void addHeader() {
        TableRow row = new TableRow(this);
        row.addView(createText("Enroll"));
        row.addView(createText("Name"));
        row.addView(createText("Room"));
        row.addView(createText("Status"));
        attendanceTable.addView(row);
    }

    private void addRow(String e, String n, String r) {
        TableRow row = new TableRow(this);

        row.addView(createText(e));
        row.addView(createText(n));
        row.addView(createText(r));

        RadioGroup rg = new RadioGroup(this);
        rg.setOrientation(RadioGroup.HORIZONTAL);

        RadioButton p = new RadioButton(this); p.setText("P");
        RadioButton a = new RadioButton(this); a.setText("A");

        rg.addView(p);
        rg.addView(a);

        row.addView(rg);
        attendanceTable.addView(row);
    }

    private TextView createText(String t) {
        TextView tv = new TextView(this);
        tv.setText(t);
        tv.setPadding(16,16,16,16);
        tv.setGravity(Gravity.CENTER);
        tv.setTextColor(Color.BLACK);
        return tv;
    }
}