package com.example.fragmentpractice;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity implements View

        .OnClickListener{
    Button b1,b2,b3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        b1 =findViewById(R.id.firstfragment);
        b2 = findViewById(R.id.secondfragment);
        b3 = findViewById(R.id.thirdfragment);

        b1.setOnClickListener(this);
        b2.setOnClickListener(this);
        b3.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if(v.getId() == R.id.firstfragment){
            loadFragment(new FirstFragment());
        }

        if(v.getId() == R.id.secondfragment){
            loadFragment(new SecondFragment());
        }

        if(v.getId() == R.id.thirdfragment){
            loadFragment(new thirdFragment());
        }

    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.view_for_fragment,fragment);
        ft.commit();
    }
}