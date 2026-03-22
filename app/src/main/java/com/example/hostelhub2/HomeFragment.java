package com.example.hostelhub2;

//import static android.os.Build.VERSION_CODES.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.AnimationTypes;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;

import java.util.ArrayList;


public class HomeFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public HomeFragment() {
        // Required empty public constructor
    }

    private CardView cardView1, cardView2, cardView3, cardView4, cardView5, cardView6;
    ImageSlider imageSlider;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        imageSlider = view.findViewById(R.id.issHomeImageslider);


        ArrayList<SlideModel> slideModelArrayList=new ArrayList<>();
        //slideModelArrayList.add(new SlideModel(R.drawable.,"certification", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.security1,"A friendly face ensuring our safety everyday.", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.camera1,"Watchful eye keeping our hostel safe.", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.table,"A simple record that helps keep track of everyone.", ScaleTypes.CENTER_CROP));
        slideModelArrayList.add(new SlideModel(R.drawable.gate,"A secure entrance that welcomes and keep protect us.", ScaleTypes.CENTER_CROP));
        imageSlider.setImageList(slideModelArrayList);
        imageSlider.setSlideAnimation(AnimationTypes.ZOOM_IN);

        cardView1 = view.findViewById(R.id.Card_View1);
        cardView2 = view.findViewById(R.id.Card_View2);

        cardView4 = view.findViewById(R.id.Card_View4);

        cardView6 = view.findViewById(R.id.Card_View6);
        cardView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context = getActivity();
                Intent intent = new Intent(context, JijauActivity.class);
                context.startActivity(intent);

            }
        });
        cardView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context=getActivity();
                Intent intent=new Intent(context, MatoshriActivity.class);
                context.startActivity(intent);
            }
        });

        cardView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context=getActivity();
                Intent intent=new Intent(context, SavitriActivity.class);
                context.startActivity(intent);
            }
        });

        cardView6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Context context=getActivity();
                Intent intent=new Intent(context, MessActivity.class );
                context.startActivity(intent);
            }
        });

        return view;
    }
}


