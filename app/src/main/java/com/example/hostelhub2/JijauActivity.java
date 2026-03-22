package com.example.hostelhub2;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class JijauActivity extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jijau);

        ImageView hostelImage = findViewById(R.id.jhostelImage);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) ImageView cctvImage = findViewById(R.id.jcctvImage);
        ImageView groundImage = findViewById(R.id.jgroundImage);
        ImageView watercoolerImage = findViewById(R.id.jwatercooler);
        ImageView roomsImage = findViewById(R.id.jrooms);
        ImageView sboxImage = findViewById(R.id.jsbox);
        ImageView alarmImage = findViewById(R.id.jalarm);
        ImageView bioImage = findViewById(R.id.jbioImage);


        // Fix Image Rotation for Matoshri Hostel Image
       /*hostelImage.setImageBitmap(getRotatedBitmap(R.drawable.matoshriho, 90));
        cctvImage.setImageBitmap(getRotatedBitmap(R.drawable.cctv, 90));
        groundImage.setImageBitmap(getRotatedBitmap(R.drawable.mground, 90));
        watercoolerImage.setImageBitmap(getRotatedBitmap(R.drawable.watercooler, 90));
        roomsImage.setImageBitmap(getRotatedBitmap(R.drawable.rooms, 90));
        sboxImage.setImageBitmap(getRotatedBitmap(R.drawable.box, 90));
        alarmImage.setImageBitmap(getRotatedBitmap(R.drawable.alarms, 90));*/
    }

    // Function to Rotate Image
    private Bitmap getRotatedBitmap(int drawableId, float angle) {
        Bitmap bitmap = BitmapFactory.decodeResource(getResources(), drawableId);
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }
}