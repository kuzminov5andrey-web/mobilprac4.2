package com.example.mobilprac42;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements ListFragment.OnFragmentSendDataListener {

    private boolean isLandscape;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Проверяем, есть ли контейнер для деталей (значит мы в альбоме)
        // В layout-land этот ID должен быть у FragmentContainerView
        isLandscape = findViewById(R.id.detail_container) != null;

        // В портретном режиме (isLandscape == false) добавляем список программно, если его еще нет
        if (savedInstanceState == null && !isLandscape) {
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.list_container, new ListFragment())
                    .commit();
        }
    }

    @Override
    public void onSendData(String data) {
        // Ищем существующий DetailFragment
        DetailFragment detailFragment = (DetailFragment) getSupportFragmentManager()
                .findFragmentById(R.id.detail_container);

        if (isLandscape) {
            if (detailFragment != null) {
                // Если фрагмент уже на экране, просто обновляем его контент
                detailFragment.updateContent(data);
            } else {
                // Если фрагмента нет, создаем новый и заменяем им содержимое контейнера
                DetailFragment newFragment = DetailFragment.newInstance(data);
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.detail_container, newFragment)
                        .commit();
            }
        } else {
            // В портретном режиме открываем новую активность
            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra("planet_name", data);
            startActivity(intent);
        }
    }
}
