package com.saveetha.legalcasesummaryanalysis;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    SharedPreferences pref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        pref = getSharedPreferences("app", MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();
        editor.putBoolean("isFirstTime", true);
        editor.apply();



        new Handler().postDelayed(() -> {

            // show second splash
            setContentView(R.layout.splash_screen_two);

            new Handler().postDelayed(() -> navigateUser(), 2000);

        }, 2000);
    }

    private void navigateUser() {

        boolean isFirstTime = pref.getBoolean("isFirstTime", true);
        boolean isLoggedIn = pref.getBoolean("isLoggedIn", false);
        String userType = pref.getString("userType", "");

        Intent intent;

        if (isFirstTime) {
            intent = new Intent(this, SliderActivity.class);
        }
        else if (!isLoggedIn) {
            intent = new Intent(this, RoleSelectionActivity.class);
        }
        else {
            if (userType.equals("lawyer"))
                intent = new Intent(this, MainActivity.class);
            else
                intent = new Intent(this, MainActivity.class);
        }

        startActivity(intent);
        finish();
    }
}
