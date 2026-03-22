package com.example.hostelhub2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class contactusActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contactus);
        setTitle("Contact Us");
        Toast.makeText(contactusActivity.this,"Contact Us Open",Toast.LENGTH_SHORT).show();


        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) EditText nameInput = findViewById(R.id.nameInput);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) EditText emailInput = findViewById(R.id.emailInput);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) EditText messageInput = findViewById(R.id.messageInput);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button sendButton = findViewById(R.id.sendButton);

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameInput.getText().toString().trim();
                String email = emailInput.getText().toString().trim();
                String message = messageInput.getText().toString().trim();

                if (name.isEmpty() || email.isEmpty() || message.isEmpty()) {
                    Toast.makeText(contactusActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    sendEmail(name, email, message);
                }
            }
        });
    }

    private void sendEmail(String name, String email, String message) {
        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
        emailIntent.setData(Uri.parse("mailto:")); // Only email apps should handle this
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"telangrerahul583@gmail.com"});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Contact Us Form Submission");
        emailIntent.putExtra(Intent.EXTRA_TEXT, "Name: " + name + "\nEmail: " + email + "\nMessage:\n" + message);

        try {
            startActivity(Intent.createChooser(emailIntent, "Send email using:"));
        } catch (Exception e) {
            Toast.makeText(this, "No email clients installed.", Toast.LENGTH_SHORT).show();
        }
    }
}
