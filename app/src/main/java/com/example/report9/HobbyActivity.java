
package com.example.report9;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HobbyActivity extends AppCompatActivity {

    EditText editHobby;
    Button btnSelectHobby;

    String[] hobbies = {
            "독서", "등산", "수영", "수집", "영화"
    };

    boolean[] selectedHobbies = new boolean[hobbies.length];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hobby);

        editHobby = findViewById(R.id.editHobby);
        btnSelectHobby = findViewById(R.id.btnSelectHobby);

        btnSelectHobby.setOnClickListener(v -> showHobbyDialog());

        getOnBackPressedDispatcher().addCallback(
                this,
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        Toast.makeText(
                                HobbyActivity.this,
                                "Back Button을 눌렀다",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );
    }

    private void showHobbyDialog() {

        boolean[] tempSelected = selectedHobbies.clone();

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("당신의 취미는?")
                .setMultiChoiceItems(
                        hobbies,
                        tempSelected,
                        (d, which, isChecked) -> {
                            tempSelected[which] = isChecked;
                        }
                )
                .setNegativeButton("Cancel",
                        (d, which) -> d.dismiss())
                .setPositiveButton("확인", null)
                .create();

        dialog.setOnShowListener(d -> {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener(v -> {

                        ArrayList<String> chosen = new ArrayList<>();

                        for (int i = 0; i < hobbies.length; i++) {
                            if (tempSelected[i]) {
                                chosen.add(hobbies[i]);
                            }
                        }

                        if (chosen.isEmpty()) {
                            Toast.makeText(
                                    this,
                                    "취미를 선택해주세요",
                                    Toast.LENGTH_SHORT
                            ).show();
                        } else {
                            selectedHobbies = tempSelected.clone();

                            editHobby.setText(
                                    String.join(", ", chosen)
                            );

                            dialog.dismiss();
                        }
                    });
        });

        dialog.getWindow();

        dialog.show();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setWindowAnimations(
                    android.R.style.Animation_Dialog
            );
        }
    }
}
