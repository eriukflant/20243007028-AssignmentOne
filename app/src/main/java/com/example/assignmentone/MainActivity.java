package com.example.assignmentone;

import android.os.Bundle;

public class MainActivity extends CampusActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        fitSystemBars(R.id.main);
    }
}
