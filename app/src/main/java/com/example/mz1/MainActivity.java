package com.example.mz1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private BottomNavigationView nav;
    private fragment_add addF;
    private fragment_dashboard dashF;
    private  fragment_login logF;
    private fragment_update upF;
    private ArrayList<String> clientList = new ArrayList<>();

    public ArrayList<String> getClientList() {
        return clientList;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fr, new fragment_dashboard())
                    .commit();
        }

        addF=new fragment_add();
        dashF =new fragment_dashboard();
        logF=new fragment_login();
        upF=new fragment_update();

        load(logF);

        nav =findViewById(R.id.bottom_navigation);
        nav.setOnItemSelectedListener(item ->{
            int id = item.getItemId();
            if (id==R.id.idhome)
                load(logF);
            if (id==R.id.idadd)
                load(addF);
            if (id==R.id.idup)
                load(upF);
            if (id==R.id.iddashboard)
                load(dashF);
            return true;
        });
    }

    private void load(@NonNull Fragment frag){
        getSupportFragmentManager().beginTransaction().replace(R.id.fr,frag).commit();
    }
}