package com.UASPraktikumSeluler.InputDataHimatif;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecycleAdapter extends RecyclerView.Adapter<RecycleAdapter.ViewHolder>
{
    private ArrayList<OpsiMenu> recyclingArrayList;
    private OnItemListener onItemListener;

    public RecycleAdapter(ArrayList<OpsiMenu> recyclingArrayList, OnItemListener onItemListener)
    {
        this.recyclingArrayList = recyclingArrayList;
        this.onItemListener = onItemListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cell_opsi, parent, false);
        return new ViewHolder(view, onItemListener);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position)
    {
        holder.recycleImage.setImageResource(recyclingArrayList.get(position).getImage());
        holder.recycleText.setText(recyclingArrayList.get(position).getName());
    }

    @Override
    public int getItemCount()
    {
        return recyclingArrayList.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener
    {
        private ImageView recycleImage;
        private TextView recycleText;
        private OnItemListener onItemListener;

        public ViewHolder(@NonNull View itemView, OnItemListener onItemListener)
        {
            super(itemView);
            recycleImage = itemView.findViewById(R.id.recycleCellImage);
            recycleText = itemView.findViewById(R.id.recycleCellText);
            this.onItemListener = onItemListener;

            itemView.setOnClickListener(this);
            itemView.setOnLongClickListener(v -> {
                onItemListener.onItemLongClick(getAdapterPosition());
                return true;
            });
        }

        @Override
        public void onClick(View view)
        {
            onItemListener.onItemClick(getAdapterPosition());
        }
    }



    public interface OnItemListener
    {
        void onItemClick(int position);
        void onItemLongClick(int position);
    }
}

