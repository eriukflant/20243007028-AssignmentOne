package com.example.assignmentone;

import android.os.Bundle;

public class DetailActivity extends CampusActivity {
    public static final String EXTRA_TOPIC_INDEX = "topic_index";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        fitSystemBars(R.id.detail_root);
    }
}
