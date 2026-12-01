package com.example.assignmentone;

import android.app.Activity;
import android.view.View;

public abstract class CampusActivity extends Activity {
    protected void fitSystemBars(int rootId) {
        View root = findViewById(rootId);
        root.setFitsSystemWindows(true);
        root.requestApplyInsets();
    }
}
