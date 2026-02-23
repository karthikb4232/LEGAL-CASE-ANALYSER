package com.saveetha.legalcasesummaryanalysis;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.progressindicator.CircularProgressIndicator;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ClientDetailActivity extends AppCompatActivity {

    TextView name,caseType,evidence,fir,history;
    Button btnAnalyze;
    CircularProgressIndicator circularProgress;
    TextView txtPercentage;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_client_detail);

        name=findViewById(R.id.txtName);
        caseType=findViewById(R.id.txtCase);
        evidence=findViewById(R.id.txtEvidence);
        fir=findViewById(R.id.txtFir);
        history=findViewById(R.id.txtHistory);

        btnAnalyze=findViewById(R.id.btnWinProbability);
        circularProgress = findViewById(R.id.circularProgress);
        txtPercentage=findViewById(R.id.txtPercentage);

        Intent i=getIntent();

        /* 🔥 ADD THESE LINES */
        name.setText(i.getStringExtra("client_name"));
        caseType.setText("Case Type: " + i.getStringExtra("case_type"));
        evidence.setText("Evidence: " + i.getStringExtra("evidence"));
        fir.setText("FIR: " + i.getStringExtra("fir"));
        history.setText("History: " + i.getStringExtra("history"));

        String caseData =
                "Case Type: "+i.getStringExtra("case_type")+"\n"+
                        "Evidence: "+i.getStringExtra("evidence")+"\n"+
                        "FIR: "+i.getStringExtra("fir")+"\n"+
                        "History: "+i.getStringExtra("history");




        btnAnalyze.setOnClickListener(v -> analyzeCase(caseData));
    }

    private void analyzeCase(String caseDetails){

        ApiService api = ApiClient.getClient().create(ApiService.class);

        api.getWinProbability(caseDetails).enqueue(new Callback<ProbabilityResponse>() {
            @Override
            public void onResponse(Call<ProbabilityResponse> call,
                                   Response<ProbabilityResponse> response) {

                if(response.body()!=null && response.body().isSuccess()){

                    int probability = response.body().getProbability();

                    circularProgress.setProgress(0);

                    ObjectAnimator animator =
                            ObjectAnimator.ofInt(circularProgress, "progress", 0, probability);

                    animator.setDuration(2000);
                    animator.setInterpolator(new AccelerateDecelerateInterpolator());

                    animator.addUpdateListener(animation -> {
                        int progress = (int) animation.getAnimatedValue();
                        txtPercentage.setText(progress + "%");

                        // Dynamic color
                        if(progress < 40){
                            circularProgress.setIndicatorColor(
                                    ContextCompat.getColor(ClientDetailActivity.this, android.R.color.holo_red_dark));
                        }
                        else if(progress < 70){
                            circularProgress.setIndicatorColor(
                                    ContextCompat.getColor(ClientDetailActivity.this, android.R.color.holo_orange_dark));
                        }
                        else{
                            circularProgress.setIndicatorColor(
                                    ContextCompat.getColor(ClientDetailActivity.this, android.R.color.holo_green_dark));
                        }
                    });

                    animator.start();

                }
            }

            @Override
            public void onFailure(Call<ProbabilityResponse> call, Throwable t) { }
        });
    }
}
