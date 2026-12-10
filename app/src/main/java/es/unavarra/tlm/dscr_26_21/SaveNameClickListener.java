package es.unavarra.tlm.dscr_26_21;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.EditText;

public class SaveNameClickListener implements View.OnClickListener {
    private final Activity activity;

    public SaveNameClickListener(Activity activity) {
        this.activity = activity;
    }

    @Override
    public void onClick(View view) {
        EditText editText = (EditText) activity.findViewById(R.id.edit_name);
        String name = editText.getText().toString();

        SharedPreferences settings = activity.getSharedPreferences("Config", 0);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString("name", name);
        editor.commit();

        activity.finish();
    }
}
