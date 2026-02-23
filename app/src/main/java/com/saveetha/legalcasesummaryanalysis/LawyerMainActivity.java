package com.saveetha.legalcasesummaryanalysis;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class LawyerMainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lawyer_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        loadFragment(new LawyerHomeFragment());

        bottomNavigationView.setOnItemSelectedListener(item -> {

            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                loadFragment(new LawyerHomeFragment());
                return true;

            } else if (itemId == R.id.nav_clients) {
                loadFragment(new ClientsFragment());
                return true;

            } else if (itemId == R.id.nav_cases) {
                loadFragment(new CasesFragment());
                return true;

            } else if (itemId == R.id.nav_profile) {
                loadFragment(new LawyerProfileFragment());
                return true;
            }

            return false;
        });

    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
