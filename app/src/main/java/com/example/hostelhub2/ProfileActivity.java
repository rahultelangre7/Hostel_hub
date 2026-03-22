package com.example.hostelhub2;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONObject;

import java.io.IOException;

import cz.msebera.android.httpclient.Header;

public class ProfileActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private static final int REQUEST_IMAGE_CAPTURE = 2;
    private static final int REQUEST_CAMERA_PERMISSION = 100;
    private static final int REQUEST_SMS_PERMISSION = 200;

    EditText etName, etEnroll, etYear, etDept, etHostel, etRoom, etPname, etPno, etCast, etPercentage;
    Button btnSave, btnChangeProfile, btnCamera, btnSend;
    ImageView profileImageView;
    ProgressBar progressBar;
    Uri selectedImageUri;

    TextView tvSavedName, tvSavedEnroll, tvSavedYear, tvSavedDept, tvSavedHostel, tvSavedRoom,
            tvSavedPname, tvSavedpno, tvSavedCast, tvSavedPercentage;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etName = findViewById(R.id.et_name);
        etEnroll = findViewById(R.id.et_enroll);
        etYear = findViewById(R.id.et_year);
        etDept = findViewById(R.id.et_dept);
        etHostel = findViewById(R.id.et_hostel);
        etRoom = findViewById(R.id.et_room);
        etPname = findViewById(R.id.et_pname);
        etPno = findViewById(R.id.et_pno);
        etCast = findViewById(R.id.et_category);
        etPercentage = findViewById(R.id.et_percentage);

        btnSave = findViewById(R.id.btn_save);
        btnChangeProfile = findViewById(R.id.btn_change_image);
        btnCamera = findViewById(R.id.btn_camera);
        btnSend = findViewById(R.id.btn_send);

        profileImageView = findViewById(R.id.img_profile);
        progressBar = findViewById(R.id.progress_bar);

        tvSavedName = findViewById(R.id.tv_saved_name);
        tvSavedEnroll = findViewById(R.id.tv_saved_enroll);
        tvSavedYear = findViewById(R.id.tv_saved_year);
        tvSavedDept = findViewById(R.id.tv_saved_dept);
        tvSavedHostel = findViewById(R.id.tv_saved_hostel);
        tvSavedRoom = findViewById(R.id.tv_saved_room);
        tvSavedPname = findViewById(R.id.tv_saved_pname);
        tvSavedpno = findViewById(R.id.tv_saved_pno);
        tvSavedCast = findViewById(R.id.tv_saved_cast);
        tvSavedPercentage = findViewById(R.id.tv_saved_percentage);

        progressBar.setVisibility(View.GONE);

        loadSavedProfile();

        btnSave.setOnClickListener(v -> saveProfile());

        btnChangeProfile.setOnClickListener(v -> openGallery());

        btnCamera.setOnClickListener(v -> openCamera());

        btnSend.setOnClickListener(v -> {
            String profileData = getProfileText();
            sendViaWhatsApp(profileData);
            // Or use this to send via SMS:
            // sendSMS(etPno.getText().toString(), profileData);
        });
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    private void openCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
        } else {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(cameraIntent, REQUEST_IMAGE_CAPTURE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera();
            } else {
                Toast.makeText(this, "Camera permission denied.", Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == REQUEST_SMS_PERMISSION) {
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                sendSMS(etPno.getText().toString(), getProfileText());
            } else {
                Toast.makeText(this, "SMS permission denied.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode,
                                    @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {
            if (requestCode == PICK_IMAGE_REQUEST) {
                selectedImageUri = data.getData();
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), selectedImageUri);
                    profileImageView.setImageBitmap(bitmap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if (requestCode == REQUEST_IMAGE_CAPTURE) {
                Bitmap photo = (Bitmap) data.getExtras().get("data");
                profileImageView.setImageBitmap(photo);
            }
        }
    }

    private void saveProfile() {
        String name = etName.getText().toString();
        String enroll = etEnroll.getText().toString();
        String year = etYear.getText().toString();
        String dept = etDept.getText().toString();
        String hostel = etHostel.getText().toString();
        String room = etRoom.getText().toString();
        String pname = etPname.getText().toString();
        String pno = etPno.getText().toString();
        String cast = etCast.getText().toString();
        String percentage = etPercentage.getText().toString();

        String url = "http://10.36.243.33:80/HostelAPI/personaldetails.php";

        RequestParams params = new RequestParams();
        params.put("name", name);
        params.put("enroll", enroll);
        params.put("year", year);
        params.put("dept", dept);
        params.put("hostel", hostel);
        params.put("room", room);
        params.put("pname", pname);
        params.put("pno", pno);
        params.put("category", cast);
        params.put("percentage", percentage);

        progressBar.setVisibility(View.VISIBLE);

        AsyncHttpClient client = new AsyncHttpClient();
        client.post(url, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(ProfileActivity.this, "Profile Saved Successfully", Toast.LENGTH_SHORT).show();

                SharedPreferences sharedPreferences = getSharedPreferences("UserProfile", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("name", name);
                editor.putString("enroll", enroll);
                editor.putString("year", year);
                editor.putString("dept", dept);
                editor.putString("hostel", hostel);
                editor.putString("room", room);
                editor.putString("pname", pname);
                editor.putString("pno", pno);
                editor.putString("percentage", percentage);
                editor.putString("category", cast);
                editor.apply();

                loadSavedProfile();
            }

            @Override
            public void onFailure(int statusCode, Header[] headers,
                                  Throwable throwable, JSONObject errorResponse) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(ProfileActivity.this, "Failed to save. Check connection.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadSavedProfile() {
        SharedPreferences sharedPreferences = getSharedPreferences("UserProfile", MODE_PRIVATE);
        etName.setText(sharedPreferences.getString("name", ""));
        etEnroll.setText(sharedPreferences.getString("enroll", ""));
        etYear.setText(sharedPreferences.getString("year", ""));
        etDept.setText(sharedPreferences.getString("dept", ""));
        etHostel.setText(sharedPreferences.getString("hostel", ""));
        etRoom.setText(sharedPreferences.getString("room", ""));
        etPercentage.setText(sharedPreferences.getString("percentage", ""));
        etCast.setText(sharedPreferences.getString("category", ""));
        etPname.setText(sharedPreferences.getString("pname", ""));
        etPno.setText(sharedPreferences.getString("pno", ""));

        tvSavedName.setText("Name: " + sharedPreferences.getString("name", ""));
        tvSavedEnroll.setText("Enroll: " + sharedPreferences.getString("enroll", ""));
        tvSavedYear.setText("Year: " + sharedPreferences.getString("year", ""));
        tvSavedDept.setText("Department: " + sharedPreferences.getString("dept", ""));
        tvSavedHostel.setText("Hostel: " + sharedPreferences.getString("hostel", ""));
        tvSavedRoom.setText("Room: " + sharedPreferences.getString("room", ""));
        tvSavedPercentage.setText("Percentage: " + sharedPreferences.getString("percentage", ""));
        tvSavedCast.setText("Category: " + sharedPreferences.getString("category", ""));
        tvSavedPname.setText("Parent Name: " + sharedPreferences.getString("pname", ""));
        tvSavedpno.setText("Parent No.: " + sharedPreferences.getString("pno", ""));
    }

    private String getProfileText() {
        return "Name: " + etName.getText().toString() + "\n" +
                "Enroll: " + etEnroll.getText().toString() + "\n" +
                "Year: " + etYear.getText().toString() + "\n" +
                "Dept: " + etDept.getText().toString() + "\n" +
                "Hostel: " + etHostel.getText().toString() + "\n" +
                "Room: " + etRoom.getText().toString() + "\n" +
                "Parent Name: " + etPname.getText().toString() + "\n" +
                "Parent No: " + etPno.getText().toString() + "\n" +
                "Category: " + etCast.getText().toString() + "\n" +
                "Percentage: " + etPercentage.getText().toString();
    }

    private void sendSMS(String phoneNo, String message) {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.SEND_SMS}, REQUEST_SMS_PERMISSION);
        } else {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(phoneNo, null, message, null, null);
            Toast.makeText(this, "SMS sent successfully!", Toast.LENGTH_SHORT).show();
        }
    }

    private void sendViaWhatsApp(String message) {
        try {
            Intent intent = new Intent();
            intent.setAction(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.setPackage("com.whatsapp");
            intent.putExtra(Intent.EXTRA_TEXT, message);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "WhatsApp not installed.", Toast.LENGTH_SHORT).show();
        }
    }
}