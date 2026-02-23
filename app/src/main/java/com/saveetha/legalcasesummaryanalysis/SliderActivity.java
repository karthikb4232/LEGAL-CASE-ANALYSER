package com.saveetha.legalcasesummaryanalysis;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class SliderActivity extends AppCompatActivity {

    ViewPager2 viewPager;
    TabLayout tabLayout;
    List<SliderModel> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slider);

        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabIndicator);

        list = new ArrayList<>();
        list.add(new SliderModel(R.drawable.slide1, "Legal Case Summarizer"));
        list.add(new SliderModel(R.drawable.slider2, "Complaint Check"));
        list.add(new SliderModel(R.drawable.slide3, "Contract Checker"));
        list.add(new SliderModel(R.drawable.slide4, "Notice Generator"));

        SliderAdapter adapter = new SliderAdapter(list, viewPager);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {}).attach();

        // Make dots clickable
        for (int i = 0; i < tabLayout.getTabCount(); i++) {
            final int index = i;
            tabLayout.getTabAt(i).view.setOnClickListener(v ->
                    viewPager.setCurrentItem(index));
        }
    }
}
