package com.example.interfejsy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder> {

    private List<Animal> items;

    public AnimalAdapter(List<Animal> items) {
        this.items = items;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        ImageView image;

        public ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.animalName);
            image = v.findViewById(R.id.animalImage);
        }
    }

    @Override
    public AnimalAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_animal, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Animal animal = items.get(position);
        holder.name.setText(animal.getName());
        holder.image.setImageResource(animal.getImageResId());
        holder.itemView.setOnClickListener(v -> animal.makeSound(v.getContext()));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
