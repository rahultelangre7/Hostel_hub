package com.example.hostelhub2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.AnimationTypes;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;

public class EventdetailsFragment extends Fragment {

    private ImageSlider imageSlider;
    private TextView tvEventHeader, tvEventDescription;
    private Button btnViewDetails;
    private EditText etEvent;

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_eventdetails, container, false);

        // Initialize UI components
        imageSlider = view.findViewById(R.id.issEventImageslider1);
        tvEventHeader = view.findViewById(R.id.tv_event_header);
        tvEventDescription = view.findViewById(R.id.tv_event_description1);
        etEvent = view.findViewById(R.id.editTextComplaint);
        btnViewDetails = view.findViewById(R.id.btn_view_detail1);

        // Set header & description
        tvEventHeader.setText("Upcoming Event");
        tvEventDescription.setText("The Rector has announced a new event in the Hostel!");

        // Image slider setup
        ArrayList<SlideModel> slideModelArrayList = new ArrayList<>();
        slideModelArrayList.add(new SlideModel(R.drawable.fresher, "Celebrating freshers party for new comers", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.bappa, "Ganesh chaturthi brings wisdom, new beginnings and blessings!", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.holi, "Holi fills life with colours of joy and unity", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.farewell, "Goodbyes are not the end but new beginnings.", ScaleTypes.CENTER_CROP));
        imageSlider.setImageList(slideModelArrayList);
        imageSlider.setSlideAnimation(AnimationTypes.ZOOM_IN);

        // Button click
        btnViewDetails.setOnClickListener(v -> {
            String eventText = etEvent.getText().toString().trim();
            if (eventText.isEmpty()) {
                Toast.makeText(getActivity(), "Please enter event details", Toast.LENGTH_SHORT).show();
            } else {
                sendEventToServer(eventText);
            }
        });

        return view;
    }

    private void sendEventToServer(String eventDetails) {
        new Thread(() -> {
            try {
                URL url = new URL("http://192.168.25.205/HostelAPI/storeevent.php"); // Use your IP
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                conn.setDoInput(true);

                String postData = "event=" + URLEncoder.encode(eventDetails, "UTF-8");

                OutputStreamWriter writer = new OutputStreamWriter(conn.getOutputStream());
                writer.write(postData);
                writer.flush();

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }

                writer.close();
                reader.close();

                String response = sb.toString();
                requireActivity().runOnUiThread(() -> {
                    Toast.makeText(getActivity(), response, Toast.LENGTH_LONG).show();
                    etEvent.setText(""); // Clear after submit
                });

            } catch (Exception e) {
                requireActivity().runOnUiThread(() ->
                        Toast.makeText(getActivity(), "Failed to send event: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }).start();
    }
}