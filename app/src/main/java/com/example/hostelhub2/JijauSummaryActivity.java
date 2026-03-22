package com.example.hostelhub2;


import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;

import org.json.JSONArray;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class JijauSummaryActivity extends AppCompatActivity {

    LinearLayout summaryLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jijau_summary);

        summaryLayout = findViewById(R.id.summaryLayout);

        String url = "http://10.36.243.33:80/HostelAPI/fetch_jijau_summary.php"; // Replace with your IP

        AsyncHttpClient client = new AsyncHttpClient();
        client.get(url, new JsonHttpResponseHandler() {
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

                            // Date heading
                            TextView dateHeader = new TextView(JijauSummaryActivity.this);
                            dateHeader.setText("Date: " + date);
                            dateHeader.setTextSize(18f);
                            dateHeader.setPadding(16, 24, 16, 12);
                            dateHeader.setTextColor(Color.BLACK);
                            summaryLayout.addView(dateHeader);

                            // Table layout
                            tableLayout = new TableLayout(JijauSummaryActivity.this);
                            TableRow headerRow = new TableRow(JijauSummaryActivity.this);
                            headerRow.addView(createTextView("Enroll"));
                            headerRow.addView(createTextView("Name"));
                            headerRow.addView(createTextView("Room"));
                            headerRow.addView(createTextView("Status"));
                            tableLayout.addView(headerRow);
                            summaryLayout.addView(tableLayout);
                        }

                        // Data rows
                        TableRow row = new TableRow(JijauSummaryActivity.this);
                        row.addView(createTextView(obj.getString("enroll")));
                        row.addView(createTextView(obj.getString("name")));
                        row.addView(createTextView(obj.getString("room")));
                        row.addView(createTextView(obj.getString("status")));
                        tableLayout.addView(row);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(JijauSummaryActivity.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(JijauSummaryActivity.this, "Failed to load summary", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private TextView createTextView(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setPadding(12, 12, 12, 12);
        tv.setTextColor(Color.DKGRAY);
        tv.setGravity(Gravity.CENTER);
        return tv;
    }
}