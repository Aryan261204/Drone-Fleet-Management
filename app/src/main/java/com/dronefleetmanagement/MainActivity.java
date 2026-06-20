package com.dronefleetmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.dronefleetmanagement.databinding.ActivityMainBinding;
import com.dronefleetmanagement.ui.adapter.DroneAdapter;
import com.dronefleetmanagement.ui.detail.DroneDetailActivity;
import com.dronefleetmanagement.viewmodel.DroneViewModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private DroneViewModel viewModel;
    private DroneAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(DroneViewModel.class);

        // RecyclerView Setup
        adapter = new DroneAdapter(
                new ArrayList<>(),
                drone -> {

                    Intent intent =
                            new Intent(
                                    MainActivity.this,
                                    DroneDetailActivity.class);

                    intent.putExtra("drone", drone);

                    startActivity(intent);

                });

        binding.recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        binding.recyclerView.setAdapter(adapter);

        // Observe LiveData
        viewModel.getDroneList().observe(this, drones -> {

            adapter.updateList(drones);

            if (drones.isEmpty()) {

                binding.tvEmpty.setVisibility(View.VISIBLE);

            } else {

                binding.tvEmpty.setVisibility(View.GONE);
            }
        });

        // Search
        binding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start,
                                          int count,
                                          int after) {

            }

            @Override
            public void onTextChanged(CharSequence s,
                                      int start,
                                      int before,
                                      int count) {

                viewModel.searchDrone(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        // Filter Spinner
        String[] filterOptions = {
                "All",
                "Flying",
                "Idle",
                "Charging"
        };

        ArrayAdapter<String> filterAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        filterOptions);

        filterAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        binding.spFilter.setAdapter(filterAdapter);

        binding.spFilter.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view,
                                               int position,
                                               long id) {

                        viewModel.filterStatus(
                                filterOptions[position]);
                    }

                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) {

                    }
                });

        // Sort Spinner
        String[] sortOptions = {
                "High To Low",
                "Low To High"
        };

        ArrayAdapter<String> sortAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        sortOptions);

        sortAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        binding.spSort.setAdapter(sortAdapter);

        binding.spSort.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view,
                                               int position,
                                               long id) {

                        if (position == 0) {

                            viewModel.sortHighToLow();

                        } else {

                            viewModel.sortLowToHigh();
                        }
                    }

                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) {

                    }
                });
    }
}