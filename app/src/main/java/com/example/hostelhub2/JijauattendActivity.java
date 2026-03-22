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

public class JijauattendActivity extends AppCompatActivity {

    private static final String BASE_URL = "http://10.36.243.33/HostelAPI/";
    private static final String HOSTEL_NAME = "Jijau";

    TableLayout attendanceTable;
    TextView dateTextView;
    Button saveButton;
    String currentDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jijauattend);

        attendanceTable = findViewById(R.id.attendanceTable);
        dateTextView = findViewById(R.id.dateTextView);
        saveButton = findViewById(R.id.saveButton);

        currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        dateTextView.setText("Date: " + currentDate);

        fetchStudentData();

        saveButton.setOnClickListener(view -> saveAttendance());
    }

    // ✅ FETCH STUDENTS
    private void fetchStudentData() {

        String url = BASE_URL + "fetchbyhostel.php?hostel=" + HOSTEL_NAME;

        AsyncHttpClient client = new AsyncHttpClient();
        client.get(url, new JsonHttpResponseHandler() {

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                try {
                    JSONArray students = response.getJSONArray("students");

                    addHeader();

                    for (int i = 0; i < students.length(); i++) {
                        JSONObject s = students.getJSONObject(i);

                        addRow(
                                s.getString("enroll"),
                                s.getString("name"),
                                s.getString("room")
                        );
                    }

                } catch (Exception e) {
                    Toast.makeText(JijauattendActivity.this, "Parsing Error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(JijauattendActivity.this, "Fetch Failed", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ✅ SAVE + JUMP
    private void saveAttendance() {

        JSONArray jsonArray = new JSONArray();

        for (int i = 1; i < attendanceTable.getChildCount(); i++) {

            TableRow row = (TableRow) attendanceTable.getChildAt(i);

            TextView enrollTV = (TextView) row.getChildAt(0);
            TextView nameTV = (TextView) row.getChildAt(1);
            TextView roomTV = (TextView) row.getChildAt(2);
            RadioGroup rg = (RadioGroup) row.getChildAt(3);

            String status = "A";

            int checkedId = rg.getCheckedRadioButtonId();
            if (checkedId != -1) {
                RadioButton rb = row.findViewById(checkedId);
                status = rb.getText().toString();
            }

            try {
                JSONObject obj = new JSONObject();

                obj.put("enroll", enrollTV.getText().toString());
                obj.put("name", nameTV.getText().toString());
                obj.put("room", roomTV.getText().toString());
                obj.put("status", status);
                obj.put("date", currentDate);

                jsonArray.put(obj);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        String url = BASE_URL + "store_jijau_attendance.php";

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("data", jsonArray.toString());

        client.post(url, params, new JsonHttpResponseHandler() {

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {

                Toast.makeText(JijauattendActivity.this, "Saved Successfully", Toast.LENGTH_SHORT).show();

                // 🔥 ALWAYS JUMP AFTER SAVE
                goToSummary();
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {

                Toast.makeText(JijauattendActivity.this, "API Failed (Still moving)", Toast.LENGTH_SHORT).show();

                // 🔥 STILL JUMP (even if API fails)
                goToSummary();
            }
        });
    }

    // 🔥 NAVIGATION METHOD (BEST PRACTICE)
    private void goToSummary() {
        Intent intent = new Intent(JijauattendActivity.this, JijauSummaryActivity.class);
        intent.putExtra("date", currentDate);
        startActivity(intent);
    }

    // ✅ TABLE HEADER
    private void addHeader() {
        TableRow row = new TableRow(this);

        row.addView(createText("Enroll"));
        row.addView(createText("Name"));
        row.addView(createText("Room"));
        row.addView(createText("Status"));

        attendanceTable.addView(row);
    }

    // ✅ TABLE ROW
    private void addRow(String e, String n, String r) {

        TableRow row = new TableRow(this);

        row.addView(createText(e));
        row.addView(createText(n));
        row.addView(createText(r));

        RadioGroup rg = new RadioGroup(this);
        rg.setOrientation(RadioGroup.HORIZONTAL);

        RadioButton p = new RadioButton(this);
        p.setText("P");

        RadioButton a = new RadioButton(this);
        a.setText("A");

        rg.addView(p);
        rg.addView(a);

        row.addView(rg);
        attendanceTable.addView(row);
    }

    private TextView createText(String t) {
        TextView tv = new TextView(this);
        tv.setText(t);
        tv.setPadding(16, 16, 16, 16);
        tv.setGravity(Gravity.CENTER);
        tv.setTextColor(Color.BLACK);
        return tv;
    }
}