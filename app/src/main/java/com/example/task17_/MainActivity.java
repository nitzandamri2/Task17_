package com.example.task17_;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;

import java.util.Random;

/**
 * פעילות ראשית המציגה חמישה לחצנים לפתיחת תיבות דו-שיח (AlertDialog) מסוגים שונים,
 * כולל תפריט כללי למעבר למסך קרדיטים ושמירת צבע הרקע בסיבוב המסך.
 *
 * @author ניצן דמרי
 * @version 1.0
 */
public class MainActivity extends AppCompatActivity {

    private static final String KEY_BG_COLOR = "bg_color";

    private ScrollView mainLayout;
    private int currentBgColor = Color.WHITE;
    private Random random;

    /**
     * אתחול המסך, קישור רכיבי ה-XML, הגדרת מאזיני הלחיצה ושחזור צבע הרקע אם המסך סובב.
     *
     * @param savedInstanceState מצב שמור במקרה של סיבוב מסך או יצירה מחדש.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.mainLayout);
        random = new Random();

        if (savedInstanceState != null) {
            currentBgColor = savedInstanceState.getInt(KEY_BG_COLOR, Color.WHITE);
            mainLayout.setBackgroundColor(currentBgColor);
        }

        Button btnMsgOnly = findViewById(R.id.btnMsgOnly);
        Button btnMsgIcon = findViewById(R.id.btnMsgIcon);
        Button btnMsgIconClose = findViewById(R.id.btnMsgIconClose);
        Button btnColorTwoBtns = findViewById(R.id.btnColorTwoBtns);
        Button btnColorThreeBtns = findViewById(R.id.btnColorThreeBtns);

        btnMsgOnly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMessageOnlyDialog();
            }
        });

        btnMsgIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMessageWithIconDialog();
            }
        });

        btnMsgIconClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMessageWithIconAndCloseDialog();
            }
        });

        btnColorTwoBtns.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTwoButtonsColorDialog();
            }
        });

        btnColorThreeBtns.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showThreeButtonsColorDialog();
            }
        });
    }

    /**
     * שמירת צבע הרקע הנוכחי לפני סיבוב המסך.
     *
     * @param outState האובייקט שאליו נשמר המידע.
     */
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_BG_COLOR, currentBgColor);
    }

    /**
     * יצירת התפריט הנשלף הכללי מתוך קובץ ה-XML שבתיקיית res/menu.
     *
     * @param menu התפריט שמוצג בחלק העליון של המסך.
     * @return true להצגת התפריט.
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    /**
     * טיפול בבחירת פריט מתוך התפריט הנשלף ומעבר למסך קרדיטים.
     *
     * @param item הפריט שנבחר בתפריט.
     * @return true אם הפריט טופל, אחרת קריאה למחלקת האב.
     */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_credits) {
            Intent intent = new Intent(MainActivity.this, CreditsActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * הצגת תיבת דו-שיח עם הודעה בלבד.
     */
    private void showMessageOnlyDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("הודעה");
        builder.setMessage("זוהי תיבת דו-שיח של הודעה בלבד.");
        builder.show();
    }

    /**
     * הצגת תיבת דו-שיח עם הודעה ואיור בלבד.
     */
    private void showMessageWithIconDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("הודעה עם איור");
        builder.setMessage("זוהי תיבת דו-שיח הכוללת איור.");
        builder.setIcon(android.R.drawable.ic_dialog_info);
        builder.show();
    }

    /**
     * הצגת תיבת דו-שיח עם הודעה, איור ולחצן לסגירת ההודעה.
     */
    private void showMessageWithIconAndCloseDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("הודעה עם לחצן סגירה");
        builder.setMessage("לחצי על הכפתור למטה כדי לסגור הודעה זו.");
        builder.setIcon(android.R.drawable.ic_dialog_alert);
        builder.setPositiveButton("סגור", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.show();
    }

    /**
     * הצגת תיבת דו-שיח להחלפת צבע הרקע עם שני לחצנים: צבע אקראי וסגירה.
     */
    private void showTwoButtonsColorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("החלפת צבע רקע");
        builder.setMessage("בחרי פעולה:");
        builder.setPositiveButton("צבע אקראי", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                setRandomBackgroundColor();
            }
        });
        builder.setNegativeButton("סגור", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.show();
    }

    /**
     * הצגת תיבת דו-שיח להחלפת צבע הרקע עם שלושה לחצנים: צבע אקראי, איפוס ללבן וסגירה.
     */
    private void showThreeButtonsColorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("החלפת צבע רקע");
        builder.setMessage("בחרי פעולה:");
        builder.setPositiveButton("צבע אקראי", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                setRandomBackgroundColor();
            }
        });
        builder.setNeutralButton("לבן", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                currentBgColor = Color.WHITE;
                mainLayout.setBackgroundColor(currentBgColor);
            }
        });
        builder.setNegativeButton("סגור", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.show();
    }

    /**
     * מגריל צבע RGB אקראי ומעדכן את צבע הרקע של המסך הראשי.
     */
    private void setRandomBackgroundColor() {
        int red = random.nextInt(256);
        int green = random.nextInt(256);
        int blue = random.nextInt(256);
        currentBgColor = Color.rgb(red, green, blue);
        mainLayout.setBackgroundColor(currentBgColor);
    }
}