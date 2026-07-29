package com.example.todo.Listeners;

import com.example.todo.Entity.Note;

public interface NotesListener {
  void onNoteClicked(Note note , int position);
}
