package com.example.hostelhub2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.AnimationTypes;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;

import org.json.JSONException;

import java.util.ArrayList;

public class EventFragment extends Fragment {

    private ImageSlider imageSlider;
    private TextView tvEventHeader, tvEventDescription, tvEventDate;
    private ImageView ivPreviousEvent;

    private static final String URL = "http://10.36.243.33:80/HostelAPI/fetchevent.php"; // Update with your IP

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_event, container, false);

        // Initialize UI components
        imageSlider = view.findViewById(R.id.issEventImageslider);
        tvEventDescription = view.findViewById(R.id.tv_event_description);
        tvEventDate = view.findViewById(R.id.tv_event_date);
        ivPreviousEvent = view.findViewById(R.id.iv_previous_event1);
         tvEventHeader=view.findViewById(R.id.tv_event_heade);
        // Set image for previous event
        ivPreviousEvent.setImageResource(R.drawable.farewell);

        // Set up image slider
        ArrayList<SlideModel> slideModelArrayList = new ArrayList<>();
        slideModelArrayList.add(new SlideModel(R.drawable.fresher, "Celebrating freshers party for new comers", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.bappa, "Ganesh chaturthi brings wisdom, new beginnings and blessings !", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.holi, "Holi feels life with colours of joy and unity", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.farewell, "Goodbyes are not the end but new beginnings.", ScaleTypes.CENTER_CROP));
        imageSlider.setImageList(slideModelArrayList);
        imageSlider.setSlideAnimation(AnimationTypes.ZOOM_IN);

        fetchEventData();

        return view;
    }

    private void fetchEventData() {
        RequestQueue queue = Volley.newRequestQueue(requireContext());

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, URL, null,
                response -> {
                    try {
                        String description = response.getString("description");
                        String date = response.getString("date");

                        tvEventHeader.setText("Upcoming Event");
                        tvEventDescription.setText(description);
                        tvEventDate.setText("Date: " + date);
                    } catch (JSONException e) {
                        tvEventDescription.setText("Error parsing data");
                    }
                },
                error -> {
                    tvEventDescription.setText("Failed to load event");
                });

        queue.add(jsonObjectRequest);
    }
}