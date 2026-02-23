package com.saveetha.legalcasesummaryanalysis;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BookAppointmentActivity extends AppCompatActivity {

    EditText caseType, evidence, fir, history;
    Button bookBtn;

    int client_id = 1;   // logged user id
    int lawyer_id = 1;   // pass from previous activity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_appointment);

        caseType = findViewById(R.id.caseType);
        evidence = findViewById(R.id.evidenceSummary);
        fir = findViewById(R.id.firDetails);
        history = findViewById(R.id.previousHistory);
        bookBtn = findViewById(R.id.bookBtn);
        client_id =getIntent().getIntExtra("client_id",0);
        lawyer_id = getIntent().getIntExtra("id",0);


        bookBtn.setOnClickListener(v -> submitAppointment());
    }

    private void submitAppointment(){

        ApiService api = ApiClient.getClient().create(ApiService.class);

        api.bookAppointment(client_id,lawyer_id,
                        caseType.getText().toString(),
                        evidence.getText().toString(),
                        fir.getText().toString(),
                        history.getText().toString())
                .enqueue(new Callback<AppointmentResponse>() {
                    @Override
                    public void onResponse(Call<AppointmentResponse> call,
                                           Response<AppointmentResponse> response) {

                        Toast.makeText(BookAppointmentActivity.this,
                                "Appointment Submitted",Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onFailure(Call<AppointmentResponse> call, Throwable t) {

                    }
                });
    }
}
