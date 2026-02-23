package com.saveetha.legalcasesummaryanalysis;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class RoleSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        LinearLayout lawyer = findViewById(R.id.lawyercard);
        LinearLayout client = findViewById(R.id.clientcard);


        SharedPreferences.Editor editor =
                getSharedPreferences("app", MODE_PRIVATE).edit();

        editor.putBoolean("isFirstTime", false);
        editor.apply();

        lawyer.setOnClickListener(v -> {
            editor.putString("userType", "lawyer");
            editor.apply();
            startActivity(new Intent(this, LawyerLoginActivity.class));
        });

        client.setOnClickListener(v -> {
            editor.putString("userType", "client");
            editor.apply();
            startActivity(new Intent(this, ClientLoginActivity.class));
        });
    }
}
