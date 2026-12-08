package ru.sicampus.lesson261208;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ru.sicampus.lesson261208.databinding.ActivityHelloBinding;

public class HelloActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.activity_hello);

        ActivityHelloBinding binding = ActivityHelloBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

        Intent intent = getIntent();

        String stringExtra = intent.getStringExtra("MainActivity");

        binding.tvHello.setText("Hello " + stringExtra);

        OnBackPressedDispatcher onBackPressedDispatcher = new OnBackPressedDispatcher();

        getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Toast.makeText(getApplicationContext(), "T", Toast.LENGTH_SHORT).show();
                setEnabled(false);
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();

        Log.d("MyLog", "Нажата кнопка вывода");
        //Toast.makeText(getApplicationContext(), "T", Toast.LENGTH_SHORT).show();
    }
}