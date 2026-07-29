package com.example.todo.Activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.myapplication.R;

import java.util.Random;

public class SplashActivity extends AppCompatActivity {

    int[]images;
    View ScreenView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        //Random Background For Splash Activity
        images = new int [] {R.drawable.firsrtw,R.drawable.secondw,R.drawable.thirdw,R.drawable.fourthw};
        ScreenView = findViewById(R.id.VIEWR);
        int Array = images.length;
        Random random = new Random();
        int Rnum = random.nextInt(Array);
        ScreenView.setBackground(ContextCompat.getDrawable((getApplicationContext()),images[Rnum]));
        //Random Background For Splash Activity



        //Splash Screen Code
        Thread thread = new Thread()
        {
            @Override
            public void run()

            {
                try
                {
                    sleep(5000);
                } catch (Exception e)

                {
                    e.printStackTrace();
                }
                finally
                {
                    Intent mainIntent = new Intent(SplashActivity.this, HomeScreen.class);
                    startActivity(mainIntent);
                }
            }
        };
        thread.start();
    }


    @Override
    protected void onPause()
    {
        super.onPause();
        finish();
    }
    //Splash Screen Code
}

