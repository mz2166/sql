package com.example.mz1;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


public class fragment_add extends Fragment {
    private EditText clientNameEditText, clientAmountEditText;
    private Button saveButton;


    public fragment_add() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_add, container, false);

    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        clientNameEditText = view.findViewById(R.id.clientname);
        clientAmountEditText = view.findViewById(R.id.clientamount);
        saveButton = view.findViewById(R.id.save);

        saveButton.setOnClickListener(v -> {
            String name = clientNameEditText.getText().toString().trim();
            String amount = clientAmountEditText.getText().toString().trim();

            if (name.isEmpty() || amount.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // إرسال البيانات للـ fragment_dashboard باستخدام FragmentResult
            Bundle result = new Bundle();
            result.putString("clientName", name);
            result.putString("clientAmount", amount);

            getParentFragmentManager().setFragmentResult("addClientRequest", result);

            // العودة إلى الفراجمنت السابق (dashboard)
            requireActivity().getSupportFragmentManager().popBackStack();
        });
    }
}