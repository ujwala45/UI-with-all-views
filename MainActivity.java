package com.example.program6;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        Button btn = findViewById(R.id.btn);
        CheckBox cb = findViewById(R.id.cb);
        ToggleButton tg = findViewById(R.id.tg);
        RadioGroup rg = findViewById(R.id.rg);
        ImageButton img = findViewById(R.id.img);

        btn.setOnClickListener(v ->
                Toast.makeText(this, "Hey Button is pressed!", Toast.LENGTH_SHORT).show());

        cb.setOnClickListener(v ->
                Toast.makeText(this,
                        cb.isChecked() ? "Check Box is checked" : "Check Box is unchecked",
                        Toast.LENGTH_SHORT).show());

        tg.setOnClickListener(v ->
                Toast.makeText(this,
                        tg.isChecked() ? "Toggle Button is ON" : "Toggle Button is OFF",
                        Toast.LENGTH_SHORT).show());

        rg.setOnCheckedChangeListener((g, id) -> {
            RadioButton r = findViewById(id);
            Toast.makeText(this,
                    r.getText() + " is checked",
                    Toast.LENGTH_SHORT).show();
        });

        img.setOnClickListener(v ->
                Toast.makeText(this, "Image Button is pressed", Toast.LENGTH_SHORT).show());
    }
}
