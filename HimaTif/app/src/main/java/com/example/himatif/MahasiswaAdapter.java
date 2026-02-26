package com.example.himatif;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import java.util.ArrayList;

public class MahasiswaAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Mahasiswa> mahasiswaList;
    private OnDeleteClickListener deleteListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(int position);
    }

    public MahasiswaAdapter(Context context, ArrayList<Mahasiswa> mahasiswaList, OnDeleteClickListener deleteListener) {
        this.context = context;
        this.mahasiswaList = mahasiswaList;
        this.deleteListener = deleteListener;
    }

    @Override
    public int getCount() {
        return mahasiswaList.size();
    }

    @Override
    public Object getItem(int position) {
        return mahasiswaList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_mahasiswa, parent, false);
        }

        TextView txtNama = convertView.findViewById(R.id.txtNama);
        TextView txtNim = convertView.findViewById(R.id.txtNim);
        TextView txtJurusan = convertView.findViewById(R.id.txtJurusan);
        Button btnHapus = convertView.findViewById(R.id.btnHapus);

        Mahasiswa mahasiswa = mahasiswaList.get(position);

        txtNama.setText("Nama: " + mahasiswa.getNama());
        txtNim.setText("NIM: " + mahasiswa.getNim());
        txtJurusan.setText("Jurusan: " + mahasiswa.getJurusan());

        btnHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (deleteListener != null) {
                    deleteListener.onDeleteClick(position);
                }
            }
        });

        return convertView;
    }
}