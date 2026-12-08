package ru.sicampus.lesson261208;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class MyLis implements View.OnClickListener{
    private Context context;
    private TextView text;
    private int count;

    public MyLis(Context context, TextView text){
        this.context = context;
        this.text = text;
    }

    @Override
    public void onClick(View view) {
        ++count;

        text.setText(Integer.toString(count));
        Toast.makeText(context, "Какой-то текст", Toast.LENGTH_LONG).show();
    }
}
