package com.example.assignmentone;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends CampusActivity {
    public static final String EXTRA_TOPIC_INDEX = "topic_index";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        fitSystemBars(R.id.detail_root);

        Resources resources = getResources();
        String[] names = resources.getStringArray(R.array.topic_names);
        String[] titles = resources.getStringArray(R.array.string_array_titles);
        String[] descriptions = resources.getStringArray(R.array.string_array_content);
        String[] imageNames = resources.getStringArray(R.array.string_array_images);
        int selection = getIntent().getIntExtra(EXTRA_TOPIC_INDEX, 0);
        int index = Math.max(0, Math.min(selection, names.length - 1));

        TextView name = findViewById(R.id.topic_name);
        TextView title = findViewById(R.id.detail_title);
        TextView body = findViewById(R.id.detail_body);
        ImageView icon = findViewById(R.id.topic_icon);

        name.setText(names[index]);
        title.setText(titles[index]);
        body.setText(descriptions[index]);
        // The supplied image array stores drawable names as text.
        int drawableId = resources.getIdentifier(imageNames[index].trim(), "drawable", getPackageName());
        icon.setImageResource(drawableId);
    }
}
