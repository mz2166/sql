package com.example.mz1;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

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

    private ArrayList<ModelClient> clientList;
    private ArrayAdapter<String> clientAdapter;
    private DBHelper dbHelper;

    private int selectedPosition = -1;
    private String currentSort = "amount";

    public fragment_dashboard() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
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

        dbHelper = new DBHelper(requireContext());
        clientList = dbHelper.selectAll();

        buttonUpdate.setEnabled(false);
        buttonDelete.setEnabled(false);

        updateListView();


        listViewClients.setOnItemClickListener((parent, itemView, position, id) -> {
            selectedPosition = position;
            buttonUpdate.setEnabled(true);
            buttonDelete.setEnabled(true);
        });


        buttonAdd.setOnClickListener(v -> {
            FragmentTransaction transaction = requireActivity()
                    .getSupportFragmentManager()
                    .beginTransaction();
            transaction.replace(R.id.fr, new fragment_add());
            transaction.addToBackStack(null);
            transaction.commit();
        });


        buttonDelete.setOnClickListener(v -> {
            if (selectedPosition >= 0) {
                new AlertDialog.Builder(requireContext())
                        .setTitle("Delete Client")
                        .setMessage("Are you sure you want to delete this client?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            ModelClient client = clientList.get(selectedPosition);
                            dbHelper.deleteById(client.getId());
                            clientList.remove(selectedPosition);
                            selectedPosition = -1;
                            buttonDelete.setEnabled(false);
                            buttonUpdate.setEnabled(false);
                            updateListView();
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });


        buttonUpdate.setOnClickListener(v -> {
            if (selectedPosition >= 0) {
                ModelClient client = clientList.get(selectedPosition);
                fragment_update updateFragment = new fragment_update();
                Bundle bundle = new Bundle();
                bundle.putLong("id", client.getId());
                updateFragment.setArguments(bundle);

                FragmentTransaction transaction = requireActivity()
                        .getSupportFragmentManager()
                        .beginTransaction();
                transaction.replace(R.id.fr, updateFragment);
                transaction.addToBackStack(null);
                transaction.commit();
            }
        });


        buttonSort.setOnClickListener(v -> {
            String[] sortOptions = {"Sort by Amount", "Sort by Name"};
            new AlertDialog.Builder(requireContext())
                    .setTitle("Sort Options")
                    .setItems(sortOptions, (dialog, which) -> {
                        if (which == 0) {
                            currentSort = "amount";
                        } else {
                            currentSort = "name";
                        }
                        sortClients();
                        updateListView();
                    })
                    .show();
        });


        getParentFragmentManager().setFragmentResultListener("addClientRequest", this,
                (requestKey, result) -> {
                    String name = result.getString("clientName");
                    int amount = Integer.parseInt(result.getString("clientAmount"));
                    ModelClient newClient = new ModelClient(name, amount, 0);
                    dbHelper.insert(newClient);
                    clientList.add(newClient);
                    sortClients();
                    updateListView();
                });
    }

    private void sortClients() {
        if (currentSort.equals("amount")) {
            Collections.sort(clientList, (c1, c2) -> c2.getamount() - c1.getamount()); // descending
        } else {
            Collections.sort(clientList, (c1, c2) -> c1.getName().compareToIgnoreCase(c2.getName()));
        }
    }

    private void updateListView() {
        ArrayList<String> displayList = new ArrayList<>();
        for (ModelClient client : clientList) {
            displayList.add(client.getName() + " - $" + client.getamount());
        }
        clientAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, displayList);
        listViewClients.setAdapter(clientAdapter);
    }

}