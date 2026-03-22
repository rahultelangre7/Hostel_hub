package com.example.hostelhub2;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    boolean doubletap = false;
    BottomNavigationView bottomNavigationView;
    SharedPreferences preferences;//used to store temparary data
    SharedPreferences.Editor editor;//used to put or edit temp data
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        preferences= PreferenceManager.getDefaultSharedPreferences(HomeActivity.this);
        editor=preferences.edit();

        boolean firstTime=preferences.getBoolean("isFirstTime",true);
        if (firstTime)
        {
            Welcome();
        }

        setTitle("Menu");

        bottomNavigationView =findViewById(R.id.homeBottomNav);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);
        bottomNavigationView.setSelectedItemId(R.id.homenav);
    }
    private void Welcome() {
        AlertDialog.Builder ad=new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Hostel Hub");
        ad.setMessage("Welcome to Hostel Hub");
        ad.setPositiveButton("Thank You", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        }).create().show();
        editor.putBoolean("isFirstTime",false).commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.homemenu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId()==R.id.menuHomeMyProfile)
        {
            Intent i=new Intent(HomeActivity.this,ProfileActivity.class);
            startActivity(i);

        } else if (item.getItemId()==R.id.menuHomeSetting) {
            Intent i=new Intent(HomeActivity.this,SettingActivity.class);
            startActivity(i);
        } else if (item.getItemId()==R.id.menuHomeContactUs) {
            Intent i=new Intent(HomeActivity.this,contactusActivity.class);
            startActivity(i);
        } else if (item.getItemId()==R.id.menuHomeAboutUs) {
            Intent i=new Intent(HomeActivity.this,AboutUsActivity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.menuHomeGatepass) {
            Intent i=new Intent(this,GatePassActivity.class);
            startActivity(i);

        }else if(item.getItemId()==R.id.menuHomeLogout) {

            logout();

        }
        return true;
    }


    private void logout()
    {
        AlertDialog.Builder ad=new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Logout");
        ad.setMessage("Are tou sure,You want to logout? ");
        ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        ad.setNegativeButton("Logout", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent=new Intent(HomeActivity.this, LoginActivity.class);
                editor.putBoolean("isLogin",false).commit();
                startActivity(intent);
            }
        }).create().show();
    }

    @Override
    public void onBackPressed() {


        super.onBackPressed();
        if (doubletap) {
            finishAffinity();
        } else {
            Toast.makeText(HomeActivity.this, "Press Again toExit App", Toast.LENGTH_SHORT).show();
            doubletap = true;
            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    doubletap = false;
                }
            }, 2000);
        }
    }

    HomeFragment homeFragment=new HomeFragment();
    StudentAttendanceFragment studentAttendanceFragment=new StudentAttendanceFragment();
    EventFragment eventFragment=new EventFragment();
    ComplaintFragment complaintFragment=new ComplaintFragment();



    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        if (item.getItemId()==R.id.homenav)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, homeFragment).commit();

        } else if (item.getItemId()==R.id.homeBottomEvent) {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, eventFragment).commit();

        }
        else if (item.getItemId()==R.id.homeBottomComplaint) {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, complaintFragment).commit();

        }
        else if (item.getItemId()==R.id.homeAttendance) {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, studentAttendanceFragment).commit();

        }
        return true;
    }
}