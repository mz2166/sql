package com.example.mz1;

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

    private ArrayList<String> clientList;
    private ArrayAdapter<String> clientAdapter;

    public fragment_dashboard() {
        // Required empty public constructor
    }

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

        // خذ القائمة من الـ Activity
        MainActivity mainActivity = (MainActivity) requireActivity();
        clientList = mainActivity.getClientList();

        clientAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, clientList);
        listViewClients.setAdapter(clientAdapter);

        // استقبال بيانات العميل من fragment_add
        getParentFragmentManager().setFragmentResultListener("addClientRequest", this, (requestKey, result) -> {
            String name = result.getString("clientName");
            String amount = result.getString("clientAmount");
            if (name != null && amount != null) {
                String clientData = name + " - $" + amount;
                clientList.add(clientData);
                clientAdapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "تمت إضافة العميل", Toast.LENGTH_SHORT).show();
            }
        });

        // زر الإضافة: يفتح fragment_add
        buttonAdd.setOnClickListener(v -> {
            FragmentTransaction transaction = requireActivity()
                    .getSupportFragmentManager()
                    .beginTransaction();
            transaction.replace(R.id.fr, new fragment_add());
            transaction.addToBackStack(null);
            transaction.commit();
        });

        // زر التحديث: يحدث أول عنصر إذا موجود
        buttonUpdate.setOnClickListener(v -> {
            if (!clientList.isEmpty()) {
                clientList.set(0, "Updated Client - $999");
                clientAdapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "تم تحديث أول عميل", Toast.LENGTH_SHORT).show();
            }
        });

        // زر الفرز
        buttonSort.setOnClickListener(v -> {
            Collections.sort(clientList);
            clientAdapter.notifyDataSetChanged();
            Toast.makeText(getContext(), "تم الفرز", Toast.LENGTH_SHORT).show();
        });

        // زر الحذف: يحذف أول عنصر إذا موجود
        buttonDelete.setOnClickListener(v -> {
            if (!clientList.isEmpty()) {
                clientList.remove(0);
                clientAdapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "تم حذف أول عميل", Toast.LENGTH_SHORT).show();
            }
        });
    }

}