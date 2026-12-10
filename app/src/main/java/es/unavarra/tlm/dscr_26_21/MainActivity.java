package es.unavarra.tlm.dscr_26_21;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button button = (Button) findViewById(R.id.my_button);
        button.setOnClickListener(new OpenSettingsClickListener());
    }

    @Override
    protected void onResume() {
        super.onResume();

        SharedPreferences settings = getSharedPreferences("Config", 0);
        String name = settings.getString("name", "");

        String greeting = getResources().getString(R.string.hello_plain);
        if (!name.equals("")) {
            greeting = greeting + " " + name;
        }
        greeting = greeting + "!";

        TextView textView = (TextView) findViewById(R.id.greeting);
        textView.setText(greeting);
    }
}
