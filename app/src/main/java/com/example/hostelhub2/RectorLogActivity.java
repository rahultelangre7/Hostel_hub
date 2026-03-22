package com.example.hostelhub2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class RectorLogActivity extends AppCompatActivity {

   EditText name,username,password,mobile;
   Button Rlogin;
   CheckBox showpass;
    SharedPreferences preferences;//used to store temparary data
    SharedPreferences.Editor editor;//used to put or edit temp data

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rector_log);
        preferences= PreferenceManager.getDefaultSharedPreferences(RectorLogActivity.this);
        editor=preferences.edit();


        name=findViewById(R.id.etLoginname);
       username=findViewById(R.id.etLoginUsername);
       password=findViewById(R.id.etLoginPassword);
       mobile=findViewById(R.id.etMobileno);
       Rlogin=findViewById(R.id.btnLoginlogin);
       showpass=findViewById(R.id.checkboxshow);
        showpass.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else {
                    password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });
        if(preferences.getBoolean("isLogin",false))
        {
            Intent intent=new Intent(RectorLogActivity.this,AdminHomeActivity.class);
            startActivity(intent);
        }

       Rlogin.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               if(name.getText().toString().isEmpty())
               {
                   name.setError("Please Enter Your Name");
               } else if (mobile.getText().toString().isEmpty()) {
                   mobile.setError("Please Enter your Mobile No.");
               } else if (mobile.getText().toString().length()!=10) {
                   mobile.setError("Invalid Mobile No.");
               }  else if (username.getText().toString().isEmpty()) {
                   username.setError("Please Enter Your Username");
               } else if (username.getText().toString().length()<8) {
                   username.setError("Usename must be Greaterthan 8");
               } else if (password.getText().toString().isEmpty()) {
                   password.setError("Please Enter Your Password");
               }else if (password.getText().toString().length()<8) {
                   password.setError("Username must be Greaterthan 8");
               } else {
                  // studentRegisterDetails();
                   Toast.makeText( RectorLogActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                   editor.putBoolean("isLogin",true).commit();
                   Intent intent=new Intent(RectorLogActivity.this, AdminHomeActivity.class);
                   startActivity(intent);
               }

           }//onclick

       });//onclicklistener

    }}

   /* private void studentRegisterDetails() {
        AsyncHttpClient client=new AsyncHttpClient();//Client and sever communication
        RequestParams params=new RequestParams();//put the data
        params.put("Fullname",name.getText().toString());
        params.put("Mobile",mobile.getText().toString());
        params.put("Username",username.getText().toString());
        params.put("Password",password.getText().toString());

        client.post("http://192.168.25.205:80/HostelAPI/StudentRegisterDetails.php",params,
                new JsonHttpResponseHandler() {
                    @Override
                    public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                        super.onSuccess(statusCode, headers, response);


                    }//onsuccess

                    @Override
                    public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                        super.onFailure(statusCode, headers, throwable, errorResponse);

                    }


                });//jsonresponsehandeler and post

        Toast.makeText( RectorLogActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
        Intent intent=new Intent(RectorLogActivity.this, AdminHomeActivity.class);
        startActivity(intent);
        finish();
    }//studentRegistrationDetails()

}*/


