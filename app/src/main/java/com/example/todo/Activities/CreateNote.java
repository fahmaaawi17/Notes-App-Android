package com.example.todo.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication.R;
import com.example.todo.DataBase.NotesDataBase;
import com.example.todo.Entity.Note;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CreateNote extends AppCompatActivity {

    private EditText inputNoteTitle;
    private EditText inputNoteSubtitle;
    private EditText inputNoteText;
    private TextView textDateTime;
    private View ViewSubtitle;
    private String SelectedNoteColor;
    private String SelectedImagePath;
    private Note alreadyAvailableNote;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_note);

        ImageView imageBack = findViewById(R.id.imageBack);
        imageBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        inputNoteTitle = findViewById(R.id.inputNoteTitle);
        inputNoteSubtitle = findViewById(R.id.inputNoteSubtitle);
        inputNoteText = findViewById(R.id.inputNote);
        textDateTime = findViewById(R.id.textDateTime);
        ViewSubtitle = findViewById(R.id.view);

        //Get Locale Date & Time
        textDateTime.setText(new SimpleDateFormat("EEEE, dd MMMM yyyy HH:mm a" , Locale.getDefault()).format(new Date()));
        //Get Locale Date & Time


        ImageView imageSave = findViewById(R.id.ImageSave);
        imageSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SaveNote();
            }
        });

        SelectedNoteColor = "#333333";
        SelectedImagePath = "";

        if(getIntent().getBooleanExtra("isViewOrUpdate",true)){
            alreadyAvailableNote = (Note) getIntent().getSerializableExtra("note");
            setViewOrUpdateNote();
        }

        initTheme();
        SetSubtitleColor();
        }
//
    private void setViewOrUpdateNote()
    {
        inputNoteTitle.setText(alreadyAvailableNote.getTitle());
        inputNoteSubtitle.setText(alreadyAvailableNote.getSubtitle());
        inputNoteText.setText(alreadyAvailableNote.getNoteText());
        textDateTime.setText(alreadyAvailableNote.getDateTime());

    }
    //

    private void SaveNote()
    {
        if(inputNoteText.getText().toString().trim().isEmpty())
        {
            Toast.makeText(this,"Note Title Can't Be Empty",Toast.LENGTH_LONG).show();
            return;
        }else if (inputNoteSubtitle.getText().toString().trim().isEmpty())
        {
            Toast.makeText(this,"Note Title Can't Be Empty",Toast.LENGTH_LONG).show();
            return;
        }

        final Note note = new Note();
        note.setTitle(inputNoteTitle.getText().toString());
        note.setSubtitle(inputNoteSubtitle.getText().toString());
        note.setNoteText(inputNoteText.getText().toString());
        note.setDateTime(textDateTime.getText().toString());
        note.setColor(SelectedNoteColor);

        if(alreadyAvailableNote !=null){
            note.setId(alreadyAvailableNote.getId());
        }

        @SuppressLint("StaticFieldLeak")

        class SaveNoteTask extends AsyncTask <Void ,Void,Void>{
            @Override
            protected Void doInBackground(Void... voids){
                NotesDataBase.getDataBase(getApplicationContext()).noteDao().insertNote(note);
                return null;
            }

            @Override
            protected void onPostExecute(Void aVoid){
                super.onPostExecute(aVoid);
                Intent intent = new Intent();
                setResult(RESULT_OK,intent);
                finish();

            }
        }

        new SaveNoteTask().execute();

        }

        private void initTheme(){

        final LinearLayout layoutTheme = findViewById(R.id.layoutColor);
        final BottomSheetBehavior<LinearLayout> bottomSheetBehavior = BottomSheetBehavior.from(layoutTheme);
        layoutTheme.findViewById(R.id.textTheme).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              if(bottomSheetBehavior.getState() != BottomSheetBehavior.STATE_EXPANDED){
                  bottomSheetBehavior.setState(BottomSheetBehavior.STATE_EXPANDED);
              }else {
                  bottomSheetBehavior.setState(BottomSheetBehavior.STATE_COLLAPSED);
              }
            }
        });

        final ImageView ImageColor1 = layoutTheme.findViewById(R.id.imageColor1);
        final ImageView ImageColor2 = layoutTheme.findViewById(R.id.imageColor2);
        final ImageView ImageColor3 = layoutTheme.findViewById(R.id.imageColor3);
        final ImageView ImageColor4 = layoutTheme.findViewById(R.id.imageColor4);
        final ImageView ImageColor5 = layoutTheme.findViewById(R.id.imageColor5);

        layoutTheme.findViewById(R.id.viewColor1).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SelectedNoteColor = "#333333";
                ImageColor1.setImageResource(R.drawable.ic_done);
                ImageColor2.setImageResource(0);
                ImageColor3.setImageResource(0);
                ImageColor4.setImageResource(0);
                ImageColor5.setImageResource(0);
                SetSubtitleColor();
            }
        });

            layoutTheme.findViewById(R.id.viewColor2).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    SelectedNoteColor = "#FDBE3B";
                    ImageColor1.setImageResource(0);
                    ImageColor2.setImageResource(R.drawable.ic_done);
                    ImageColor3.setImageResource(0);
                    ImageColor4.setImageResource(0);
                    ImageColor5.setImageResource(0);
                    SetSubtitleColor();
                }
            });

            layoutTheme.findViewById(R.id.viewColor3).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    SelectedNoteColor = "#FF4842";
                    ImageColor1.setImageResource(0);
                    ImageColor2.setImageResource(0);
                    ImageColor3.setImageResource(R.drawable.ic_done);
                    ImageColor4.setImageResource(0);
                    ImageColor5.setImageResource(0);
                    SetSubtitleColor();
                }
            });

            layoutTheme.findViewById(R.id.viewColor4).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    SelectedNoteColor = "#3A52FC";
                    ImageColor1.setImageResource(0);
                    ImageColor2.setImageResource(0);
                    ImageColor3.setImageResource(0);
                    ImageColor4.setImageResource(R.drawable.ic_done);
                    ImageColor5.setImageResource(0);
                    SetSubtitleColor();
                }
            });

            layoutTheme.findViewById(R.id.viewColor5).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    SelectedNoteColor = "#000000";
                    ImageColor1.setImageResource(0);
                    ImageColor2.setImageResource(0);
                    ImageColor3.setImageResource(0);
                    ImageColor4.setImageResource(0);
                    ImageColor5.setImageResource(R.drawable.ic_done);
                    SetSubtitleColor();
                }
            });

            if(alreadyAvailableNote != null && alreadyAvailableNote.getColor() != null && !alreadyAvailableNote.getColor().trim().isEmpty())
            {
                switch (alreadyAvailableNote.getColor()){
                    case "#FDBE3B":
                        layoutTheme.findViewById(R.id.viewColor2).performClick();
                        break;
                    case "#FF4842":
                        layoutTheme.findViewById(R.id.viewColor3).performClick();
                        break;
                    case "#3A52FC":
                        layoutTheme.findViewById(R.id.viewColor4).performClick();
                        break;
                    case "#000000":
                        layoutTheme.findViewById(R.id.viewColor5).performClick();
                        break;


                }
            }



        }

        private void SetSubtitleColor()
        {
            GradientDrawable gradientDrawable = (GradientDrawable) ViewSubtitle.getBackground();
            gradientDrawable.setColor(Color.parseColor(SelectedNoteColor));

        }
    }
