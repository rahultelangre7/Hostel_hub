package com.example.hostelhub2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    ImageView ivlogo;
    TextView tvtitle;
    Animation animationtranslate;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        ivlogo= findViewById(R.id.ivsplashlogo);

        ScaleAnimation scaleAnimation=new ScaleAnimation(0.5f,1.2f,0.5f,1.2f,Animation.RELATIVE_TO_SELF,0.5f,Animation.RELATIVE_TO_SELF,0.5f);
        scaleAnimation.setDuration(1500);
        scaleAnimation.setFillAfter(true);
        ivlogo.startAnimation(scaleAnimation);


        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
              Intent intent=new Intent(SplashActivity.this,WhoActivity.class);
 //               Intent intent=new Intent(SplashActivity.this,GatePassActivity.class);
                startActivity(intent);
                finish();
            }
        },3000);


    }
}
