package com.dronefleetmanagement.ui.detail;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.dronefleetmanagement.data.model.Drone;
import com.dronefleetmanagement.databinding.ActivityDroneDetailBinding;

public class DroneDetailActivity extends AppCompatActivity {

    private ActivityDroneDetailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        binding =
                ActivityDroneDetailBinding.inflate(
                        getLayoutInflater());

        setContentView(binding.getRoot());

        Drone drone =
                (Drone) getIntent()
                        .getSerializableExtra("drone");

        if (drone != null) {

            binding.tvDroneId.setText(
                    "Drone ID : " + drone.getDroneId());

            binding.tvDroneName.setText(
                    "Drone Name : " + drone.getDroneName());

            binding.tvBattery.setText(
                    "Battery : " + drone.getBattery() + "%");

            binding.tvStatus.setText(
                    "Status : " + drone.getStatus());

            binding.tvLocation.setText(
                    "Location : " + drone.getLocation());

            binding.tvAltitude.setText(
                    "Altitude : " + drone.getAltitude());

            binding.tvSpeed.setText(
                    "Speed : " + drone.getSpeed());

            binding.tvLastUpdated.setText(
                    "Last Updated : " + drone.getLastUpdated());

        }
    }
}