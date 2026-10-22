
package com.example.report9;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Report2Activity extends AppCompatActivity {

    TextView btnAlert, btnInput, btnHobby;

    String[] hobbies = {
            "독서", "등산", "수영", "수집", "영화"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report2);

        btnAlert = findViewById(R.id.btnAlert);
        btnInput = findViewById(R.id.btnInput);
        btnHobby = findViewById(R.id.btnHobby);

        btnAlert.setOnClickListener(v -> showAlertDialog());
        btnInput.setOnClickListener(v -> showInputDialog());
        btnHobby.setOnClickListener(v -> showHobbyDialog());
    }

    // 첫 번째 버튼: 알림 다이얼로그
    private void showAlertDialog() {

        new AlertDialog.Builder(this)
                .setTitle("알림")
                .setMessage("이번주 레포트는 Dialog 입니다")
                .setPositiveButton("확인", (dialog, which) -> {
                    Toast.makeText(
                            this,
                            "확인했습니다",
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .show();
    }

    // 두 번째 버튼: 입력 다이얼로그
    private void showInputDialog() {

        EditText editName = new EditText(this);
        editName.setHint("이름 입력");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 16, 40, 16);
        layout.addView(editName);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(layout)
                .setNegativeButton("Cancel",
                        (d, which) -> d.dismiss())
                .setPositiveButton("OK", null)
                .create();

        dialog.setOnShowListener(d -> {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener(v -> {

                        String name = editName.getText()
                                .toString().trim();

                        if (name.isEmpty()) {

                            Toast.makeText(
                                    this,
                                    "입력해주세요",
                                    Toast.LENGTH_SHORT
                            ).show();

                        } else {

                            Toast.makeText(
                                    this,
                                    name,
                                    Toast.LENGTH_SHORT
                            ).show();

                            dialog.dismiss();
                        }
                    });
        });

        dialog.show();
    }

    // 세 번째 버튼: 취미 선택 다이얼로그 (홀수 학번)
    private void showHobbyDialog() {

        boolean[] selected = new boolean[hobbies.length];

        new AlertDialog.Builder(this)
                .setTitle("당신의 취미는?")
                .setMultiChoiceItems(
                        hobbies,
                        selected,
                        (dialog, which, isChecked) -> {
                            selected[which] = isChecked;
                        }
                )
                .setPositiveButton("닫기", (dialog, which) -> {

                    ArrayList<String> chosen = new ArrayList<>();

                    for (int i = 0; i < hobbies.length; i++) {
                        if (selected[i]) {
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

                        Toast.makeText(
                                this,
                                "취미 : " + String.join(", ", chosen),
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .show();
    }
}
