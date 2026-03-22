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

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class RegistrationActivity extends AppCompatActivity {

    EditText etName,etMobileNo,etEmailId,etUsername,etPassword;
    Button btnRegister;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    CheckBox showpass;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);
        setTitle("Registration Activity");

        preferences= PreferenceManager.getDefaultSharedPreferences(RegistrationActivity.this);
        editor=preferences.edit();

        etName = findViewById(R.id.etregname);
        etMobileNo = findViewById(R.id.etregphone);
        etEmailId = findViewById(R.id.etregemail);
        etUsername = findViewById(R.id.etregusername);
        etPassword = findViewById(R.id.etregpassword);
        btnRegister = findViewById(R.id.btnRegistration);
        showpass=findViewById(R.id.checkbox);
        showpass.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    etPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else {
                    etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(etName.getText().toString().isEmpty())
                {
                    etName.setError("Please Enter Your Name");
                } else if (etMobileNo.getText().toString().isEmpty()) {
                    etMobileNo.setError("Please Enter your Mobile No.");
                } else if (etMobileNo.getText().toString().length()!=10) {
                    etMobileNo.setError("Invalid Mobile No.");
                } else if (etEmailId.getText().toString().isEmpty()) {
                    etEmailId.setError("Please Enter your Email Id");
                } else if (!etEmailId.getText().toString().contains("@") || !etEmailId.getText().toString().contains(".com")) {
                    etEmailId.setError("Invalid Email id");
                } else if (etUsername.getText().toString().isEmpty()) {
                    etUsername.setError("Please Enter Your Username");
                } else if (etUsername.getText().toString().length()<8) {
                    etUsername.setError("Usename must be Greaterthan 8");
                } else if (!etUsername.getText().toString().matches(".*[A-Z].*")) {
                    etUsername.setError("Please Enter at least 1 Uppercase letter");
                } else if (!etUsername.getText().toString().matches(".*[a-z].*")) {
                    etUsername.setError("Please Enter at least 1 Lowercase letter");
                }else if (!etUsername.getText().toString().matches(".*[0-9].*")) {
                    etUsername.setError("Please Enter at least 1 Number");
                }else if (!etUsername.getText().toString().matches(".*[@,!,#,$,%,^,&,*,+,=].*")) {
                    etUsername.setError("Please Enter at least 1 Special Symbol");
                } else if (etPassword.getText().toString().isEmpty()) {
                    etPassword.setError("Please Enter Your Password");
                }else if (etPassword.getText().toString().length()<8) {
                    etPassword.setError("Username must be Greaterthan 8");
                } else {
                    studentRegisterDetails();

                }

            }//onclick

        });//onclicklistener

    }//oncreate

    private void studentRegisterDetails() {
        AsyncHttpClient client=new AsyncHttpClient();//Client and sever communication
        RequestParams params=new RequestParams();//put the data
        params.put("name",etName.getText().toString());
        params.put("phoneno",etMobileNo.getText().toString());
        params.put("email",etEmailId.getText().toString());
        params.put("username",etUsername.getText().toString());
        params.put("password",etPassword.getText().toString());

        client.post("http://10.36.243.33:80/HostelAPI/StudentRegisterDetails.php",params,
                new JsonHttpResponseHandler() {
                    @Override
                    public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                        super.onSuccess(statusCode, headers, response);

                        // try {
                        //String status=response.getString("success");





                        //}
                        // catch(JSONException e)
                        //{
                        // throw new RuntimeException(e);
                        //}



                    }//onsuccess

                    @Override
                    public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                        super.onFailure(statusCode, headers, throwable, errorResponse);

                    }







                });//jsonresponsehandeler and post

        Toast.makeText(RegistrationActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
        Intent intent=new Intent(RegistrationActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }//studentRegistrationDetails()


}

