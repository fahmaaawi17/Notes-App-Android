package com.example.todo.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.myapplication.R;

public class HomeScreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_screen);



        Button NotePad = findViewById(R.id.button17);
        final Intent intent = new Intent(this, com.example.todo.Activities.NotePad.class);
        NotePad.setOnClickListener(new View.OnClickListener() {
              @Override
                  public void onClick(View view) {

                      startActivity(intent);

                  }
            });
    }
}

      