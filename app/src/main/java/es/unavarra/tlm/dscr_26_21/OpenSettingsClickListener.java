package es.unavarra.tlm.dscr_26_21;

import android.content.Intent;
import android.view.View;

public class OpenSettingsClickListener implements View.OnClickListener {
    @Override
    public void onClick(View view) {
        Intent intent = new Intent(view.getContext(), SettingsActivity.class);
        view.getContext().startActivity(intent);
    }
}
