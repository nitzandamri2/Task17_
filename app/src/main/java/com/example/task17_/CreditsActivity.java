package com.example.task17_;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

/**
 * מסך קרדיטים המציג מידע על מפתחת האפליקציה ומאפשר חזרה למסך הראשי.
 *
 * @author ניצן דמרי
 * @version 1.0
 */
public class CreditsActivity extends AppCompatActivity {

    /**
     * אתחול מסך הקרדיטים והגדרת לחצן החזרה למסך הראשי.
     *
     * @param savedInstanceState מצב שמור במקרה של סיבוב מסך.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_credits);

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}