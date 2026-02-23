package com.saveetha.legalcasesummaryanalysis;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class LawyerDetailActivity extends AppCompatActivity {

    ImageView image;
    TextView name, specialization, experience, location, rating;
    Button bookBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lawyer_detail);

        image = findViewById(R.id.detailImage);
        name = findViewById(R.id.detailName);
        specialization = findViewById(R.id.detailSpecialization);
        experience = findViewById(R.id.detailExperience);
        location = findViewById(R.id.detailLocation);
        rating = findViewById(R.id.detailRating);
        bookBtn = findViewById(R.id.bookAppointmentBtn);

        Intent i = getIntent();
        int lawyerId = i.getIntExtra("id",0);

        String lawyerName = i.getStringExtra("name");
        String lawyerSpecialization = i.getStringExtra("specialization");
        int lawyerExperience = i.getIntExtra("experience",0);
        String lawyerLocation = i.getStringExtra("location");
        float lawyerRating = i.getFloatExtra("rating",0);
        String imageUrl = i.getStringExtra("image");

        name.setText(lawyerName);
        specialization.setText("Specialization: " + lawyerSpecialization);
        experience.setText("Experience: " + lawyerExperience + " years");
        location.setText("Location: " + lawyerLocation);
        rating.setText("Rating: ⭐ " + lawyerRating);

        Glide.with(this)
                .load(imageUrl)
                .placeholder(R.drawable.ic_profile)
                .into(image);

        bookBtn.setOnClickListener(v -> {
            SharedPreferences pref = getSharedPreferences("app", Context.MODE_PRIVATE);
            int clientId = pref.getInt("id", -1);
            Intent intent = new Intent(LawyerDetailActivity.this,
                    BookAppointmentActivity.class);
            intent.putExtra("client_id", clientId);
            intent.putExtra("lawyer_id", lawyerId);
            intent.putExtra("lawyer_name", lawyerName);
            startActivity(intent);
        });
    }
}
