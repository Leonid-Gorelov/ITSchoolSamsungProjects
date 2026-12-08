package ru.sicampus.lesson261208;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.color.MaterialColors;

import ru.sicampus.lesson261208.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private int count = 0;

    private final int[] materialColors = {
            android.R.attr.colorPrimary,
            com.google.android.material.R.attr.colorSecondary,
            com.google.android.material.R.attr.colorTertiary,
            androidx.appcompat.R.attr.colorError
    };

    private String[] texts;

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        texts = new String[]{getString(R.string.one_hundred_clicks), getString(R.string.two_hundred_clicks), getString(R.string.three_hundred_clicks), getString(R.string.four_hundred_clicks), getString(R.string.five_hundred_clicks), getString(R.string.six_hundred_clicks), getString(R.string.seven_hundred_clicks), getString(R.string.eight_hundred_clicks), getString(R.string.nine_hundred_clicks), getString(R.string.one_thousand_clicks), getString(R.string.one_thousand_five_hundred_clicks), getString(R.string.two_thousand_clicks), getString(R.string.five_thousand_clicks), getString(R.string.ten_thousand_clicks)};

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());


        setContentView(binding.getRoot());

        //Button btn = findViewById(R.id.btn_click);

        binding.btninc.setOnClickListener(new MyLis(this, binding.tvCounter));

//        binding.btninc.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                ++count;
//
//                view.setBackgroundColor(MaterialColors.getColor(view, materialColors[Math.abs(count) % materialColors.length]));
//
//                checkCountNumber(10_000, texts.length - 1, binding.googText);
//                checkCountNumber(5000, texts.length - 2, binding.googText);
//                checkCountNumber(2000, texts.length - 3, binding.googText);
//                checkCountNumber(1500, texts.length - 4, binding.googText);
//                checkCountNumber(1000, texts.length - 5, binding.googText);
//                checkCountNumber(900, texts.length - 6, binding.googText);
//                checkCountNumber(800, texts.length - 7, binding.googText);
//                checkCountNumber(700, texts.length - 8, binding.googText);
//                checkCountNumber(600, texts.length - 9, binding.googText);
//                checkCountNumber(500, texts.length - 10, binding.googText);
//                checkCountNumber(400, texts.length - 11, binding.googText);
//                checkCountNumber(300, texts.length - 12, binding.googText);
//                checkCountNumber(200, texts.length - 13, binding.googText);
//                checkCountNumber(100, texts.length - 14, binding.googText);
//
//                binding.tvCounter.setText(Integer.toString(count));
//
//
//            }
//        });

//        binding.btnDec.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                --count;
//
//                //if (DynamicColors.isDynamicColorAvailable()) {
//                view.setBackgroundColor(MaterialColors.getColor(view, materialColors[Math.abs(count) % materialColors.length]));
//                //}
//
//                binding.tvCounter.setText(Integer.toString(count));
//            }
//        });

        binding.btnHello.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, HelloActivity.class);

                intent.putExtra("MainActivity", binding.etText.getText().toString());

                startActivity(intent);
            }
        });

        Log.d("MainActivity", "Стартанул onCreate");
    }

    private void checkCountNumber(int target, int indexOfText, TextView textView) {
        if (count > target + 3) {
            return;
        }

        boolean isSetText = false;

        for (int i = target; i < target + 3; i++) {
            if (count == i) {
                isSetText = true;
                textView.setText(texts[indexOfText]);

                Log.d("MainActivity", indexOfText + " ");
            }
        }

        if (!isSetText) {
            textView.setText("");
        }
    }

    @Override
    protected void onStart() {
        super.onStart();

        Log.d("MainActivity", "Стартанул onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();

        mediaPlayer = MediaPlayer.create(this, R.raw.backgroud);

        mediaPlayer.setLooping(true);
        mediaPlayer.start();

        Log.d("MainActivity", "Стартанул onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();

        mediaPlayer.pause();

        Log.d("MainActivity", "Стартанул onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();

        Log.d("MainActivity", "Стартанул onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        Log.d("MainActivity", "Стартанул onDestroy");
    }

    @Override
    protected void onRestart() {
        super.onRestart();

        Log.d("MainActivity", "Стартанул onRestart");
    }
}
