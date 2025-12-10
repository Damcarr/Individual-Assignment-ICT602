package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    TextView txtName, txtMatric, txtCourse, txtGitHub, txtYear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        txtName = findViewById(R.id.txtName);
        txtMatric = findViewById(R.id.txtMatric);
        txtCourse = findViewById(R.id.txtCourse);
        txtGitHub = findViewById(R.id.txtGitHub);
        txtYear = findViewById(R.id.txtYear);

        txtName.setText("Adam Amsyar Shahrizan");
        txtMatric.setText("Matric No: 2023699768");
        txtCourse.setText("CDCS240");
        txtGitHub.setText("GitHub Repo: https://github.com/Damcarr/Individual-Assignment-ICT602");
        txtYear.setText("© 2025 Adam Amsyar Shahrizan. All rights reserved.");
    }
}
