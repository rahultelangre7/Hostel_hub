package com.example.hostelhub2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.*;
import org.json.*;

import cz.msebera.android.httpclient.Header;

public class MatoshriSummaryActivity extends AppCompatActivity {

    LinearLayout summaryLayout;

    private static final String BASE_URL = "http://10.36.243.33:80/HostelAPI/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matoshri_summary);

        summaryLayout = findViewById(R.id.summaryLayout);

        fetchSummary();
    }

    private void fetchSummary() {

        String url = BASE_URL + "fetch_matoshri_summary.php";

        new AsyncHttpClient().get(url, new JsonHttpResponseHandler() {

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONArray response) {
                try {

                    String currentDate = "";
                    TableLayout tableLayout = null;

                    for (int i = 0; i < response.length(); i++) {

                        JSONObject obj = response.getJSONObject(i);
                        String date = obj.getString("date");

                        if (!date.equals(currentDate)) {
                            currentDate = date;

                            TextView dateHeader = new TextView(MatoshriSummaryActivity.this);
                            dateHeader.setText("Date: " + date);
                            dateHeader.setTextSize(18);
                            dateHeader.setPadding(16,24,16,12);
                            dateHeader.setTextColor(Color.BLACK);

                            summaryLayout.addView(dateHeader);

                            tableLayout = new TableLayout(MatoshriSummaryActivity.this);

                            TableRow header = new TableRow(MatoshriSummaryActivity.this);
                            header.addView(createText("Enroll"));
                            header.addView(createText("Name"));
                            header.addView(createText("Room"));
                            header.addView(createText("Status"));

                            tableLayout.addView(header);
                            summaryLayout.addView(tableLayout);
                        }

                        TableRow row = new TableRow(MatoshriSummaryActivity.this);
                        row.addView(createText(obj.getString("enroll")));
                        row.addView(createText(obj.getString("name")));
                        row.addView(createText(obj.getString("room")));
                        row.addView(createText(obj.getString("status")));

                        tableLayout.addView(row);
                    }

                } catch (Exception e) {
                    Toast.makeText(MatoshriSummaryActivity.this, "Error", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private TextView createText(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setPadding(12,12,12,12);
        tv.setGravity(Gravity.CENTER);
        tv.setTextColor(Color.DKGRAY);
        return tv;
    }
}