package com.saveetha.legalcasesummaryanalysis;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CaseDetailActivity extends AppCompatActivity {

    TextView section, issue, example, punishment, description;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_case_detail);

        section = findViewById(R.id.section);
        issue = findViewById(R.id.issue);
        example = findViewById(R.id.example);
        punishment = findViewById(R.id.punishment);
        description = findViewById(R.id.description);

        Intent i = getIntent();

        section.setText(i.getStringExtra("section"));
        issue.setText(i.getStringExtra("issue"));
        example.setText(i.getStringExtra("example_case"));
        punishment.setText(i.getStringExtra("punishment"));
        description.setText(i.getStringExtra("description"));
    }
}
