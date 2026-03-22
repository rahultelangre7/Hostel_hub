package com.example.hostelhub2;



import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

public class AttendanceFragment extends Fragment {

    CardView jijauCard, savitriCard, matoshriCard;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_attendance, container, false);

        jijauCard = view.findViewById(R.id.jijauCard);
        savitriCard = view.findViewById(R.id.savitriCard);
        matoshriCard = view.findViewById(R.id.matoshriCard);

        jijauCard.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), JijauattendActivity.class));
        });

        savitriCard.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), SavitriattendActivity.class));
        });

        matoshriCard.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), MatoshriattendActivity.class));
        });

        return view;
    }
}