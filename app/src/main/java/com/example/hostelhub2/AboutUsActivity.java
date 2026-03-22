package com.example.hostelhub2;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class AboutUsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us); // Link to the XML layout

        // Enable the back button in the action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("About Us"); // Set the title of the activity
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Show the back button
        }
    }

    // Handle the back button click
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed(); // Go back to the previous activity
        return true;
    }
}