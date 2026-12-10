package es.unavarra.tlm.dscr_26_21;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        SharedPreferences settings = getSharedPreferences("Config", 0);
        EditText editText = (EditText) findViewById(R.id.edit_name);
        editText.setText(settings.getString("name", ""));

        Button button = (Button) findViewById(R.id.save_button);
        button.setOnClickListener(new SaveNameClickListener(this));
    }
}
