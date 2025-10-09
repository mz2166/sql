package com.example.mz1;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Collections;


public class fragment_dashboard extends Fragment {
    private ListView listViewClients;
    private Button buttonAdd, buttonUpdate, buttonSort, buttonDelete;

    private ArrayList<String> clientList;
    private ArrayAdapter<String> clientAdapter;



    public fragment_dashboard() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        listViewClients = view.findViewById(R.id.listViewClients);
        buttonAdd = view.findViewById(R.id.buttonAdd);
        buttonUpdate = view.findViewById(R.id.buttonUpdate);
        buttonSort = view.findViewById(R.id.buttonSort);
        buttonDelete = view.findViewById(R.id.buttonDelete);

        // Sample data — you can later replace this with real data (e.g., from a database)
        clientList = new ArrayList<>();
        clientList.add("Client A - $100");
        clientList.add("Client B - $200");

        clientAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, clientList);
        listViewClients.setAdapter(clientAdapter);

        // Add button clicked
        buttonAdd.setOnClickListener(v -> {
            // For now, add dummy data — later use a dialog or form
            clientList.add("New Client - $0");
            clientAdapter.notifyDataSetChanged();
            Toast.makeText(getContext(), "Client added", Toast.LENGTH_SHORT).show();
        });

        // Update button clicked
        buttonUpdate.setOnClickListener(v -> {
            if (!clientList.isEmpty()) {
                clientList.set(0, "Updated Client - $999");
                clientAdapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "First client updated", Toast.LENGTH_SHORT).show();
            }
        });

        // Sort button clicked
        buttonSort.setOnClickListener(v -> {
            Collections.sort(clientList);
            clientAdapter.notifyDataSetChanged();
            Toast.makeText(getContext(), "Sorted", Toast.LENGTH_SHORT).show();
        });

        // Delete button clicked
        buttonDelete.setOnClickListener(v -> {
            if (!clientList.isEmpty()) {
                clientList.remove(0); // remove first client
                clientAdapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "First client deleted", Toast.LENGTH_SHORT).show();
            }
        });
    }

}