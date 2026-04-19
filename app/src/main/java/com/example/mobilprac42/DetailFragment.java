package com.example.mobilprac42;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Date;

public class DetailFragment extends Fragment {

    public DetailFragment() {
        super(R.layout.fragment_detail);
    }

    public static DetailFragment newInstance(String planetName) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putString("name", planetName);
        fragment.setArguments(args);
        return fragment;
    }

    public void updateContent(String planetName) {
        if (getView() != null) {
            TextView nameTv = getView().findViewById(R.id.planet_name);
            TextView infoTv = getView().findViewById(R.id.planet_info);
            if (nameTv != null && infoTv != null) {
                nameTv.setText(planetName);
                infoTv.setText(getString(R.string.planet_info_template, planetName));
            }
            
            // Обновляем аргументы, чтобы данные сохранялись при пересоздании
            Bundle args = getArguments();
            if (args != null) {
                args.putString("name", planetName);
            }
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView nameTv = view.findViewById(R.id.planet_name);
        TextView infoTv = view.findViewById(R.id.planet_info);
        Button btn = view.findViewById(R.id.btn_status);

        if (getArguments() != null) {
            String name = getArguments().getString("name");
            nameTv.setText(name);
            infoTv.setText(getString(R.string.planet_info_template, name));
        }

        btn.setOnClickListener(v -> {
            String currentTime = new Date().toString();
            infoTv.setText(getString(R.string.signal_received, currentTime));
        });
    }
}
