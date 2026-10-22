
package com.example.report9;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Report3Activity extends AppCompatActivity {

    Button btnSpinner, btnHorizontal, btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report3);

        btnSpinner = findViewById(R.id.btnSpinner);
        btnHorizontal = findViewById(R.id.btnHorizontal);
        btnLogin = findViewById(R.id.btnLogin);

        btnSpinner.setOnClickListener(v -> showSpinnerDialog());
        btnHorizontal.setOnClickListener(v -> showHorizontalDialog());
        btnLogin.setOnClickListener(v -> showLoginDialog());
    }

    private void showSpinnerDialog() {
        ProgressDialog dialog = new ProgressDialog(this);
        dialog.setTitle("스피너 프로그레스");
        dialog.setMessage("잠시만 기다려 주세요...");
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setCancelable(true);
        dialog.show();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
        }, 5000);
    }

    private void showHorizontalDialog() {
        ProgressDialog dialog = new ProgressDialog(this);
        dialog.setTitle("수평 프로그레스");
        dialog.setMessage("진행 중...");
        dialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        dialog.setMax(100);
        dialog.setProgress(0);
        dialog.setCancelable(true);
        dialog.show();

        Handler handler = new Handler(Looper.getMainLooper());

        Runnable task = new Runnable() {
            int progress = 0;

            @Override
            public void run() {
                if (!dialog.isShowing()) {
                    return;
                }

                progress += 10;
                dialog.setProgress(progress);

                if (progress < 100) {
                    handler.postDelayed(this, 500);
                } else {
                    handler.postDelayed(() -> {
                        if (dialog.isShowing()) {
                            dialog.dismiss();
                        }
                    }, 500);
                }
            }
        };

        handler.postDelayed(task, 500);
    }

    private void showLoginDialog() {

        View dialogView = getLayoutInflater()
                .inflate(R.layout.dialog_login, null);

        EditText editUsername =
                dialogView.findViewById(R.id.editUsername);

        EditText editPassword =
                dialogView.findViewById(R.id.editPassword);

        Button btnCancelLogin =
                dialogView.findViewById(R.id.btnCancelLogin);

        Button btnConfirmLogin =
                dialogView.findViewById(R.id.btnConfirmLogin);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .create();

        btnCancelLogin.setOnClickListener(v -> dialog.dismiss());

        btnConfirmLogin.setOnClickListener(v -> {

            String username = editUsername.getText()
                    .toString().trim();

            String password = editPassword.getText()
                    .toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                        this,
                        "아이디와 비밀번호를 입력해주세요",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Toast.makeText(
                        this,
                        "로그인 확인: " + username,
                        Toast.LENGTH_SHORT
                ).show();

                dialog.dismiss();
            }
        });

        dialog.show();
    }
}
