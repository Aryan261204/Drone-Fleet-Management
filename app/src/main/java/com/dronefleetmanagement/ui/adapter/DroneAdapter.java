package com.dronefleetmanagement.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.dronefleetmanagement.data.model.Drone;
import com.dronefleetmanagement.databinding.ItemDroneBinding;

import java.util.List;


public class DroneAdapter extends RecyclerView.Adapter<DroneAdapter.DroneViewHolder> {

    private List<Drone> droneList;
    private OnDroneClickListener listener;

    public DroneAdapter(List<Drone> droneList,
                        OnDroneClickListener listener) {

        this.droneList = droneList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public DroneViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        ItemDroneBinding binding = ItemDroneBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false);

        return new DroneViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DroneViewHolder holder, int position) {

        Drone drone = droneList.get(position);

        holder.binding.tvDroneId.setText(drone.getDroneId());

        holder.binding.tvDroneName.setText(drone.getDroneName());

        holder.binding.tvBattery.setText(drone.getBattery() + "%");

        holder.binding.tvStatus.setText(drone.getStatus());

        holder.binding.tvLocation.setText(drone.getLocation());

        holder.binding.progressBattery.setProgress(drone.getBattery());
        if(drone.getBattery()>50){

            holder.binding.tvBatteryStatus.setText("Healthy Battery");

        }
        else if(drone.getBattery()>=20){

            holder.binding.tvBatteryStatus.setText("Warning Battery");

        }
        else{

            holder.binding.tvBatteryStatus.setText("Critical Battery");

        }
        holder.itemView.setOnClickListener(v -> {

            listener.onDroneClick(drone);

        });
    }
    public void updateList(List<Drone> newList) {
        this.droneList = newList;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return droneList.size();
    }

    static class DroneViewHolder extends RecyclerView.ViewHolder {

        ItemDroneBinding binding;

        public DroneViewHolder(ItemDroneBinding binding) {

            super(binding.getRoot());

            this.binding = binding;
        }
    }
}