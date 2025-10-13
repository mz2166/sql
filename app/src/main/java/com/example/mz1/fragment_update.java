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


public class fragment_update extends Fragment {
    private EditText clientNameEditText, clientAmountEditText;
    private Button saveButton;
    private DBHelper dbHelper;
    private long clientId;



    public fragment_update() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_update, container, false);
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        clientNameEditText = view.findViewById(R.id.clientname);
        clientAmountEditText = view.findViewById(R.id.clientamount);
        saveButton = view.findViewById(R.id.save);
        dbHelper = new DBHelper(requireContext());

        if (getArguments() != null) {
            clientId = getArguments().getLong("id");
            ModelClient client = dbHelper.selectById(clientId);
            if (client != null) {
                clientNameEditText.setText(client.getName());
                clientAmountEditText.setText(String.valueOf(client.getamount()));
            }
        }

        saveButton.setOnClickListener(v -> {
            String newName = clientNameEditText.getText().toString().trim();
            String newAmountStr = clientAmountEditText.getText().toString().trim();

            if (newName.isEmpty() || newAmountStr.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int newAmount = Integer.parseInt(newAmountStr);
            ModelClient client = new ModelClient(newName, newAmount, clientId);
            dbHelper.update(client);

            Toast.makeText(getContext(), "Client updated successfully", Toast.LENGTH_SHORT).show();

            requireActivity().getSupportFragmentManager().popBackStack();
        });
    }
}