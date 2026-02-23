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

public class ClientSignupActivity extends AppCompatActivity {

    EditText name, age, email, password;
    Button signup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_signup);

        name = findViewById(R.id.name);
        age = findViewById(R.id.age);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        signup = findViewById(R.id.signupBtn);

        signup.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {

        ApiService api = ApiClient.getClient().create(ApiService.class);

        Call<SignupResponse> call = api.clientSignup(
                name.getText().toString(),
                age.getText().toString(),
                email.getText().toString(),
                password.getText().toString()
        );

        call.enqueue(new Callback<SignupResponse>() {
            @Override
            public void onResponse(Call<SignupResponse> call,
                                   Response<SignupResponse> response) {

                if(response.body().isSuccess()){
                    Toast.makeText(ClientSignupActivity.this,
                            "Registration Successful",
                            Toast.LENGTH_SHORT).show();

                    finish(); // go back to login
                }
            }

            @Override
            public void onFailure(Call<SignupResponse> call, Throwable t) {

            }
        });
    }
}
