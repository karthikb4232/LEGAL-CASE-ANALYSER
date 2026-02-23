package com.saveetha.legalcasesummaryanalysis;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ClientLoginActivity extends AppCompatActivity {

    EditText email, password;
    TextView signup;
    Button login;
    SharedPreferences pref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_login);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        login = findViewById(R.id.loginBtn);
        signup = findViewById(R.id.clickHere);


        login.setOnClickListener(v -> doLogin());
        signup.setOnClickListener(v -> startActivity(new Intent(
                ClientLoginActivity.this,
                ClientSignupActivity.class)));
    }

    private void doLogin() {

        ApiService api = ApiClient.getClient().create(ApiService.class);

        Call<LoginResponse> call =
                api.clientLogin(email.getText().toString(),
                        password.getText().toString());

        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call,
                                   Response<LoginResponse> response) {

                if(response.body().isSuccess()){
                    pref = getSharedPreferences("app", MODE_PRIVATE);
                    SharedPreferences.Editor editor = pref.edit();
                    editor.putBoolean("isLoggedIn", true);
                    editor.putString("userType", "client");
                    editor.putInt("id", response.body().getUser_id());
                    editor.apply();
                    startActivity(new Intent(
                            ClientLoginActivity.this,
                            MainActivity.class));
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {

            }
        });
    }
}
