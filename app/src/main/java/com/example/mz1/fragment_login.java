package com.example.mz1;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


public class fragment_login extends Fragment {
    private EditText etUsername, etPassword;
    private Button btnLogin, btnSignup, btnExit;

    private SharedPreferences sharedPreferences;

    private static final String PREF_NAME = "loginPrefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PASSWORD = "password";



    public fragment_login() {
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_login, container, false);
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize views
        etUsername = view.findViewById(R.id.et_username);
        etPassword = view.findViewById(R.id.et_password);
        btnLogin = view.findViewById(R.id.btn_login);
        btnSignup = view.findViewById(R.id.btn_signup);
        btnExit = view.findViewById(R.id.btn_exit);

        // Get SharedPreferences instance
        sharedPreferences = requireActivity().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        // LOGIN button logic
        btnLogin.setOnClickListener(v -> {
            String inputUsername = etUsername.getText().toString().trim();
            String inputPassword = etPassword.getText().toString().trim();

            String savedUsername = sharedPreferences.getString(KEY_USERNAME, null);
            String savedPassword = sharedPreferences.getString(KEY_PASSWORD, null);

            if (savedUsername == null || savedPassword == null) {
                Toast.makeText(getActivity(), "No user found. Please sign up.", Toast.LENGTH_SHORT).show();
            } else if (inputUsername.equals(savedUsername) && inputPassword.equals(savedPassword)) {
                Toast.makeText(getActivity(), "Login successful!", Toast.LENGTH_SHORT).show();
                fragment_dashboard dash =new fragment_dashboard();
                FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
                transaction.replace(R.id.fr,dash);
                transaction.addToBackStack(null);
                transaction.commit();
            } else {
                Toast.makeText(getActivity(), "Invalid username or password.", Toast.LENGTH_SHORT).show();
            }
        });

        // SIGNUP button logic
        btnSignup.setOnClickListener(v -> {
            String newUsername = etUsername.getText().toString().trim();
            String newPassword = etPassword.getText().toString().trim();

            if (newUsername.isEmpty() || newPassword.isEmpty()) {
                Toast.makeText(getActivity(), "Username or Password cannot be empty", Toast.LENGTH_SHORT).show();
            } else {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(KEY_USERNAME, newUsername);
                editor.putString(KEY_PASSWORD, newPassword);
                editor.apply();

                Toast.makeText(getActivity(), "Signup successful! You can now log in.", Toast.LENGTH_SHORT).show();
            }
        });

        // EXIT button logic
        btnExit.setOnClickListener(v -> {
            requireActivity().finishAffinity(); // Exits the app
        });
    }

}