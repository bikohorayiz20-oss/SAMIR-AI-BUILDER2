
package com.samir.aibuilder;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 40, 24, 24);
        layout.setBackgroundColor(Color.rgb(15, 18, 32));

        TextView title = new TextView(this);
        title.setText("SAMIR AI BUILDER");
        title.setTextSize(27);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Build Apps & Websites with AI");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(16);
        layout.addView(subtitle);

        EditText prompt = new EditText(this);
        prompt.setHint("Describe your app or website...");
        prompt.setTextColor(Color.WHITE);
        prompt.setHintTextColor(Color.GRAY);
        prompt.setMinLines(5);
        prompt.setGravity(Gravity.TOP);
        layout.addView(prompt);

        Button build = new Button(this);
        build.setText("GENERATE PROJECT");
        layout.addView(build);

        build.setOnClickListener(v -> {
            String text = prompt.getText().toString().trim();

            if (text.isEmpty()) {
                Toast.makeText(this,
                    "Please enter your prompt",
                    Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                    "Prompt received!",
                    Toast.LENGTH_SHORT).show();
            }
        });

        setContentView(layout);
    }
}
