package ru.sicampus.homework261208_2_7_2;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import ru.sicampus.homework261208_2_7_2.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private String login = "admin";
    private String password = "password";

    ActivityMainBinding binding;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

        binding.buttonLogIn.setOnClickListener(view -> {
            if (!binding.editTextLogIn.getText().toString().equals(login) || !binding.editTextPassword.getText().toString().equals(password)) {
                Intent intent = new Intent(this, RegistrationActivity.class);

                binding.textLogIn.setText("Error");
                binding.textLogIn.setTextColor(Color.RED);

                startActivityForResult(intent, RegistrationActivity.REQUEST_CODE);
            } else {
                binding.textLogIn.setText("Sucessful");
                binding.textLogIn.setTextColor(Color.GREEN);
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        switch (requestCode) {
            case RegistrationActivity.REQUEST_CODE:
                switch (requestCode) {
                    case RegistrationActivity.RESULT_OK:
                        login = data.getStringExtra("login");
                        password = data.getStringExtra("password");

                        binding.editTextLogIn.setText(login);
                        binding.editTextPassword.setText("");
                        break;
                }

                break;
        }
    }
}
