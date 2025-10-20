package com.example.weekend.fragments;

import androidx.appcompat.app.AppCompatActivity;

public interface IActionModeController {
    void startActionMode();
    void finishActionMode();
    void updateActionModeTitle(int count);
}