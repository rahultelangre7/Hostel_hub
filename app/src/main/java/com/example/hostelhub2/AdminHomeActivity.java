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

public class AdminHomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    boolean doubletap = false;
    BottomNavigationView bottomNavigationView;
    SharedPreferences preferences;//used to store temparary data
    SharedPreferences.Editor editor;//used to put or edit temp data
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        preferences= PreferenceManager.getDefaultSharedPreferences(AdminHomeActivity.this);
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
        AlertDialog.Builder ad=new AlertDialog.Builder(AdminHomeActivity.this);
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
        inflater.inflate(R.menu.adminhomemenu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
       if (item.getItemId()==R.id.RmenuHomeSetting) {
            Intent i=new Intent(AdminHomeActivity.this,SettingActivity.class);
            startActivity(i);
        } else if (item.getItemId()==R.id.RmenuHomeContactUs) {
            Intent i=new Intent(AdminHomeActivity.this,contactusActivity.class);
            startActivity(i);
        } else if (item.getItemId()==R.id.RmenuHomeAboutUs) {
            Intent i=new Intent(AdminHomeActivity.this,AboutUsActivity.class);
            startActivity(i);
        }
        else if (item.getItemId()==R.id.RmenuHomeGatepass) {
            Intent i=new Intent(AdminHomeActivity.this,AdminGatepassActivity.class);
            startActivity(i);
        }else if(item.getItemId()==R.id.RmenuHomeLogout) {

            logout();

        }
        return true;
    }


    private void logout()
    {
        AlertDialog.Builder ad=new AlertDialog.Builder(AdminHomeActivity.this);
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
                Intent intent=new Intent(AdminHomeActivity.this, LoginActivity.class);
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
            Toast.makeText(AdminHomeActivity.this, "Press Again To Exit", Toast.LENGTH_SHORT).show();
            Intent i=new Intent(AdminHomeActivity.this,WhoActivity.class);
            startActivity(i);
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
    AttendanceFragment attendanceFragment=new AttendanceFragment();
    EventFragment eventFragment=new EventFragment();
    EventdetailsFragment eventdetailsFragment=new EventdetailsFragment();
    AdminComplaintFragment admincomplaintFragment=new AdminComplaintFragment();



    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        if (item.getItemId()==R.id.homenav)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, homeFragment).commit();

        } else if (item.getItemId()==R.id.homeAttendance) {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, attendanceFragment).commit();

        } else if (item.getItemId()==R.id.homeBottomEvent) {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, eventdetailsFragment).commit();

        }else if (item.getItemId()==R.id.homeBottomComplaint) {
            getSupportFragmentManager().beginTransaction().replace(R.id.homeFramelayout, admincomplaintFragment).commit();

        }
        return true;
    }
}