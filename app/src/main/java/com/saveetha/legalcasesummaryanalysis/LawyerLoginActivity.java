package com.saveetha.legalcasesummaryanalysis;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LawyerLoginActivity extends AppCompatActivity {

    EditText email,password;
    Button login;
    SharedPreferences pref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lawyer_login);

        email=findViewById(R.id.email);
        password=findViewById(R.id.password);
        login=findViewById(R.id.loginBtn);

        login.setOnClickListener(v -> loginLawyer());
    }

    private void loginLawyer(){

        ApiService api=ApiClient.getClient().create(ApiService.class);

        Call<LawyerLoginResponse> call=
                api.lawyerLogin(email.getText().toString(),
                        password.getText().toString());

        call.enqueue(new Callback<LawyerLoginResponse>() {
            @Override
            public void onResponse(Call<LawyerLoginResponse> call,
                                   Response<LawyerLoginResponse> response) {

                if(response.body().isSuccess()){
                    pref = getSharedPreferences("app", MODE_PRIVATE);
                    SharedPreferences.Editor editor = pref.edit();
                    editor.putInt("lawyer_id", response.body().getId());
                    editor.putBoolean("isLoggedIn", true);
                    editor.putString("userType", "lawyer");
                    editor.apply();
                    startActivity(new Intent(
                            LawyerLoginActivity.this,
                            LawyerMainActivity.class));
                }
            }

            @Override
            public void onFailure(Call<LawyerLoginResponse> call, Throwable t) {

            }
        });
    }
}
