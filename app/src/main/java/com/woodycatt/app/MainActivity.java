package com.woodycatt.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {
    private boolean isAlternateGreeting = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final TextView greetingText = findViewById(R.id.greetingText);
        Button changeButton = findViewById(R.id.changeButton);

        changeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isAlternateGreeting = !isAlternateGreeting;
                if (isAlternateGreeting) {
                    greetingText.setText("Hello, Android!");
                } else {
                    greetingText.setText("Hello from Woodycatt!");
                }
            }
        });
    }
}
