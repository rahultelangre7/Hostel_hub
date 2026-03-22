package com.example.hostelhub2;



import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.loopj.android.http.*;
import org.json.*;

import cz.msebera.android.httpclient.Header;

public class SavitriSummaryActivity extends AppCompatActivity {

    LinearLayout summaryLayout;

    private static final String BASE_URL = "http://10.36.243.33/HostelAPI/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_savitri_summary);

        summaryLayout = findViewById(R.id.summaryLayout);

        fetchSummary();
    }

    private void fetchSummary() {

        String url = BASE_URL + "fetch_savitri_summary.php";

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

                            TextView dateHeader = new TextView(SavitriSummaryActivity.this);
                            dateHeader.setText("Date: " + date);
                            dateHeader.setTextSize(18);
                            dateHeader.setPadding(16, 24, 16, 12);
                            dateHeader.setTextColor(Color.BLACK);
                            summaryLayout.addView(dateHeader);

                            tableLayout = new TableLayout(SavitriSummaryActivity.this);

                            TableRow header = new TableRow(SavitriSummaryActivity.this);
                            header.addView(createText("Enroll"));
                            header.addView(createText("Name"));
                            header.addView(createText("Room"));
                            header.addView(createText("Status"));

                            tableLayout.addView(header);
                            summaryLayout.addView(tableLayout);
                        }

                        TableRow row = new TableRow(SavitriSummaryActivity.this);
                        row.addView(createText(obj.getString("enroll")));
                        row.addView(createText(obj.getString("name")));
                        row.addView(createText(obj.getString("room")));
                        row.addView(createText(obj.getString("status")));

                        tableLayout.addView(row);
                    }

                } catch (Exception e) {
                    Toast.makeText(SavitriSummaryActivity.this, "Error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(SavitriSummaryActivity.this, "Failed to load", Toast.LENGTH_SHORT).show();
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