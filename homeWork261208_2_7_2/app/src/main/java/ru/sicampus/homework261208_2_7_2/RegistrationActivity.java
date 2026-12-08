package ru.sicampus.homework261208_2_7_2;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import ru.sicampus.homework261208_2_7_2.databinding.ActivityRegistrationBinding;

public class RegistrationActivity extends AppCompatActivity {
    public static final int REQUEST_CODE = 1;
    public static final int RESULT_OK = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityRegistrationBinding binding = ActivityRegistrationBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

        binding.buttonCreateAccount.setOnClickListener(view -> {
            Intent intent = new Intent();

            intent.putExtra("login", binding.editTextLogIn.getText().toString());
            intent.putExtra("password", binding.editTextPassword.getText().toString());

            setResult(RESULT_OK, intent);
            finish();
        });
    }
}
