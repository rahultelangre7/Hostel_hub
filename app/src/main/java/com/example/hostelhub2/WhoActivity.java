package com.example.hostelhub2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class WhoActivity extends AppCompatActivity {

    Button btnRector,btnStudent;
    SharedPreferences preferences;//used to store temparary data
    SharedPreferences.Editor editor;//used to put or edit temp data
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_who);

        preferences= PreferenceManager.getDefaultSharedPreferences(WhoActivity.this);
        editor=preferences.edit();

        if(preferences.getBoolean("ischoose",false))
        {
            Intent intent=new Intent(WhoActivity.this,HomeActivity.class);
            startActivity(intent);
        }


        btnRector=findViewById(R.id.btnRector);
        btnStudent=findViewById(R.id.btnStudent);


        btnRector.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent=new Intent(WhoActivity.this,RectorLogActivity.class);
                startActivity(intent);
                editor.putBoolean("ischoose",true).commit();
                finish();
            }
        });

        btnStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(WhoActivity.this,LoginActivity.class);
                startActivity(intent);
                editor.putBoolean("ischoose",true).commit();
                finish();
            }
        });



    }
}