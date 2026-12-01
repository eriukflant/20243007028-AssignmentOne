package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends CampusActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        fitSystemBars(R.id.main);
    }

    public void openTopic(View button) {
        Toast.makeText(this, getString(R.string.topic_clicked, button.getContentDescription()),
                Toast.LENGTH_SHORT).show();
        // The button tag is the topic's position in arrays.xml.
        int topic = Integer.parseInt(button.getTag().toString());
        Intent detail = new Intent(this, DetailActivity.class);
        detail.putExtra(DetailActivity.EXTRA_TOPIC_INDEX, topic);
        startActivity(detail);
    }
}
