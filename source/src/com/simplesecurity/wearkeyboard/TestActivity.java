package com.simplesecurity.wearkeyboard;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.content.Context;
import android.text.InputType;
import android.view.Gravity;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class TestActivity extends Activity {

    @Override
    public void onCreate(Bundle state) {

        super.onCreate(state);

        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL);
        int w = getResources().getDisplayMetrics().widthPixels;
        panel.setPadding(w/8,w/10,w/8,0);
        panel.setBackgroundColor(Color.rgb(21,25,30));

        TextView title = new TextView(this);
        title.setText("WearKeyboard");
        title.setTextSize(12);
        title.setTextColor(Color.rgb(117,229,161));
        title.setGravity(Gravity.CENTER);

        EditText field = new EditText(this);
        field.setHint("Input test");
        field.setTextColor(Color.WHITE);
        field.setTextSize(14);
        field.setSaveEnabled(false);
        field.setInputType(
            InputType.TYPE_CLASS_TEXT |
            InputType.TYPE_TEXT_FLAG_MULTI_LINE |
            InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
        );

        field.setImeOptions(
            EditorInfo.IME_FLAG_NO_EXTRACT_UI |
            EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING |
            EditorInfo.IME_FLAG_NO_ENTER_ACTION
        );

        Button picker = new Button(this);
        picker.setText("Choose keyboard");
        picker.setAllCaps(false);

        picker.setOnClickListener(
            new android.view.View.OnClickListener() {
                @Override
                public void onClick(android.view.View v) {
                    InputMethodManager manager =
                        (InputMethodManager)getSystemService(
                            Context.INPUT_METHOD_SERVICE
                        );

                    manager.showInputMethodPicker();
                }
            }
        );

        panel.addView(title);
        panel.addView(field);
        // Keyboard selection remains available via ADB.

        setContentView(panel);
    }
}
