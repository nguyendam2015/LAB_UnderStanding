package com.example.lifecycer;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lifecycer.R;

public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d("MainActivity", "onCreate");
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, new InputFragment())
                    .commit();
        }

        Button sendToFragmentButton = findViewById(R.id.sendToFragmentButton);
        sendToFragmentButton.setOnClickListener(v -> {
            // Pop the back stack to return to InputFragment
            getSupportFragmentManager().popBackStack();

            // Send data to the InputFragment
            Bundle result = new Bundle();
            result.putString("bundleKey", "Data from Activity");
            getSupportFragmentManager().setFragmentResult("requestKey", result);
        });
    }

    @Override
    public void sendInput(String input) {
        // When receiving data from InputFragment → replace with DisplayFragment
        DisplayFragment displayFragment = DisplayFragment.newInstance("Data from Fragment: " + input);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, displayFragment)
                .addToBackStack(null)
                .commit();
    }

    @Override
    protected void onStart() {
        Log.d("MainActivity", "onStart");
        super.onStart();
    }
    @Override
    protected void onResume() {
        Log.d("MainActivity", "onResume");
        super.onResume();
    }
    @Override
    protected void onPause() {
        Log.d("MainActivity", "onPause");
        super.onPause();
    }
    @Override
    protected void onStop() {
        Log.d("MainActivity", "onStop");
        super.onStop();
    }
    @Override
    protected void onDestroy() {
        Log.d("MainActivity", "onDestroy");
        super.onDestroy();
    }
}
