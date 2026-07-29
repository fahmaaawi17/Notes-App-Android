package com.example.todo.adapters;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.todo.Entity.Note;
 import com.example.todo.Listeners.NotesListener;

import java.util.List;

public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.NoteViewHolder>
{

    private List<Note> notes;
    private NotesListener notesListener;

  public NotesAdapter(List<Note> notes , NotesListener notesListener){
       this.notes = notes;
     this.notesListener = notesListener;
   }



    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new NoteViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_container_note,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, final int position) {
        holder.setNote(notes.get(position));
      holder.layoutNote.setOnClickListener(new View.OnClickListener() {
           @Override
          public void onClick(View view) {
              notesListener.onNoteClicked(notes.get(position), position);
           }
       });

    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder
    {
        TextView TextTitle;
        TextView TextSubtitle;
        TextView TextDateTime;
        LinearLayout layoutNote;

        public NoteViewHolder(@NonNull View itemView)
        {
            super(itemView);
            TextTitle = itemView.findViewById(R.id.textTitle);
            TextSubtitle = itemView.findViewById(R.id.textSubtitle);
            TextDateTime = itemView.findViewById(R.id.textDateTime);
            layoutNote = itemView.findViewById(R.id.LayotNote);

        }


        void setNote(Note note)
        {
            TextTitle.setText(note.getTitle());
            if(note.getSubtitle().trim().isEmpty()){
                TextSubtitle.setVisibility(View.GONE);
            }else {
                TextSubtitle.setText(note.getSubtitle());
            }

            TextDateTime.setText(note.getDateTime());
            GradientDrawable gradientDrawable = (GradientDrawable) layoutNote.getBackground();
            if(note.getColor() != null ){
                gradientDrawable.setColor(Color.parseColor(note.getColor()));
            }else
                gradientDrawable.setColor(Color.parseColor("#333333"));
        }


    }
}
