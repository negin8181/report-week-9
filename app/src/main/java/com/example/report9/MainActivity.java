
package com.example.report9;

import android.os.Bundle;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editGrade;

    String[] grades = {
            "1학년", "2학년", "3학년", "4학년"
    };

    int selectedGrade = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editGrade = findViewById(R.id.editGrade);

        editGrade.setOnClickListener(v -> showGradeDialog());
    }

    private void showGradeDialog() {

        selectedGrade = -1;

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        LinearLayout titleLayout = new LinearLayout(this);
        titleLayout.setOrientation(LinearLayout.HORIZONTAL);
        titleLayout.setGravity(android.view.Gravity.CENTER_VERTICAL);
        titleLayout.setPadding(24, 24, 16, 16);

        TextView icon = new TextView(this);
        icon.setText("✹");
        icon.setTextColor(Color.RED);
        icon.setTextSize(28);

        TextView title = new TextView(this);
        title.setText("몇학년 입니까?");
        title.setTextColor(Color.BLACK);
        title.setTextSize(18);
        title.setPadding(12, 0, 0, 0);

        titleLayout.addView(icon);
        titleLayout.addView(title);

        builder.setCustomTitle(titleLayout);

        builder.setSingleChoiceItems(
                grades,
                -1,
                (dialog, which) -> {
                    selectedGrade = which;
                }
        );

        builder.setPositiveButton("닫기", (dialog, which) -> {
            if (selectedGrade != -1) {
                editGrade.setText(grades[selectedGrade]);
            }
        });

        AlertDialog dialog = builder.create();
        dialog.show();
    }
}
