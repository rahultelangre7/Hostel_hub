package com.example.hostelhub2;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class StudentAttendanceFragment extends Fragment {

    private LinearLayout attendanceContainer;
    private String enroll;
    private String hostel;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    private final String FETCH_URL = "http://10.36.243.33:80/HostelAPI/studentattendfetch.php";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student_attendance, container, false);
        attendanceContainer = view.findViewById(R.id.attendanceContainer);

        preferences=getActivity().getSharedPreferences("UserProfile", Context.MODE_PRIVATE);
        editor=preferences.edit();

        // Fetch enroll and hostel from SharedPreferences

        enroll = preferences.getString("enroll", "");
        hostel = preferences.getString("hostel", "");

        if (TextUtils.isEmpty(enroll) || TextUtils.isEmpty(hostel)) {
            Toast.makeText(getContext(), "Student information not found!", Toast.LENGTH_SHORT).show();
            return view;
        }

        fetchAttendance();
        return view;
    }

    private void fetchAttendance() {
        new AsyncTask<Void, Void, String>() {
            @Override
            protected String doInBackground(Void... voids) {
                try {
                    String urlString = FETCH_URL + "?enroll=" + enroll + "&hostel=" + hostel;
                    URL url = new URL(urlString);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");

                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder builder = new StringBuilder();
                    String line;

                    while ((line = reader.readLine()) != null) {
                        builder.append(line);
                    }

                    return builder.toString();
                } catch (Exception e) {
                    return null;
                }
            }

            @Override
            protected void onPostExecute(String result) {
                if (TextUtils.isEmpty(result)) {
                    Toast.makeText(getContext(), "Error fetching attendance", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    JSONArray array = new JSONArray(result);

                    for (int i = 0; i < array.length(); i++) {
                        JSONObject obj = array.getJSONObject(i);
                        String name = obj.getString("name");
                        String date = obj.getString("date");
                        String status = obj.getString("status");

                        addAttendanceCard(name, date, status);
                    }

                } catch (Exception e) {
                    Toast.makeText(getContext(), "Parsing error", Toast.LENGTH_SHORT).show();
                }
            }
        }.execute();
    }

    private void addAttendanceCard(String name, String date, String status) {
        TextView tv = new TextView(getContext());
        tv.setText("Name: " + name + "\nDate: " + date + "\nStatus: " + status);
        tv.setTypeface(null, Typeface.NORMAL);
        tv.setPadding(24, 24, 24, 24);
        tv.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 0, 0, 30);
        tv.setLayoutParams(lp);

        attendanceContainer.addView(tv);
    }
}