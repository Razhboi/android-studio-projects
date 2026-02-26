package com.UASPraktikumSeluler.InputDataHimatif;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity ;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.view.View;
import android.widget.Button;

import java.util.ArrayList;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;

public class MainActivity extends AppCompatActivity implements RecycleAdapter.OnItemListener {

    RecyclerView recyclerView;
    public static ArrayList<OpsiMenu> recyclingArrayList = new ArrayList<OpsiMenu>();
    private static final int ADD_ITEM_REQUEST_CODE = 100;
    private ActivityResultLauncher<Intent> addItemLauncher;
    private RecycleAdapter recycleAdapter;
    private ActivityResultLauncher<Intent> formLauncher;
    private int editingPosition = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initialiseList();
        setUpRecycler();
        recyclingArrayList = DataManager.loadList(this);
        // Set default if list is empty
        if (recyclingArrayList.isEmpty()) {
            initialiseList();  // same as before
            DataManager.saveList(this, recyclingArrayList);
        }
        setUpRecycler();
        formLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        String name = data.getStringExtra("name");
                        String type = data.getStringExtra("type");

                        if (editingPosition == -1) {
                            // Create
                            OpsiMenu newItem = new OpsiMenu(String.valueOf(recyclingArrayList.size()), name, R.drawable.hima, type);
                            recyclingArrayList.add(newItem);
                            recycleAdapter.notifyItemInserted(recyclingArrayList.size() - 1);
                        } else {
                            // Update
                            OpsiMenu item = recyclingArrayList.get(editingPosition);
                            item.setName(name);
                            item.setType(type);
                            recycleAdapter.notifyItemChanged(editingPosition);
                            editingPosition = -1;
                        }

                        DataManager.saveList(this, recyclingArrayList);
                    }
                }
        );
        findViewById(R.id.addNewItemButton).setOnClickListener(v -> {
            editingPosition = -1;
                Intent intent = new Intent(MainActivity.this, TambahCell.class);
            formLauncher.launch(intent);
        });
    }
    private void showDeleteDialog(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus data")
                .setMessage("Data Mahasiswa akan dihapus")
                .setPositiveButton("Ya", (dialog, which) -> {
                    recyclingArrayList.remove(position);
                    recycleAdapter.notifyItemRemoved(position);
                    DataManager.saveList(this, recyclingArrayList);
                })
                .setNegativeButton("Tidak", null)
                .show();
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ADD_ITEM_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            String name = data.getStringExtra("name");
            String type = data.getStringExtra("type");

            // Use default image for now
            int newId = recyclingArrayList.size();
            OpsiMenu newItem = new OpsiMenu(String.valueOf(newId), name, R.drawable.hima, type);
            recyclingArrayList.add(newItem);

            recyclerView.getAdapter().notifyItemInserted(newId);
        }
    }


    private void initialiseList()
    {
        OpsiMenu Mahasiswa1 = new OpsiMenu("0", "Mahasiswa 1", R.drawable.hima, "Aluminium");
        recyclingArrayList.add(Mahasiswa1);

        OpsiMenu Mahasiswa2 = new OpsiMenu("1", "Mahasiswa 2", R.drawable.hima, "Cardboard");
        recyclingArrayList.add(Mahasiswa2);
    }

    private void setUpRecycler()
    {
        recyclerView = findViewById(R.id.recyleview);
        recycleAdapter = new RecycleAdapter(recyclingArrayList, this);  // <== set the field
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(), 2);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(recycleAdapter);
    }
    @Override
    public void onItemLongClick(int position) {
        showDeleteDialog(position);
    }
    @Override
    public void onItemClick(int position)
    {
        editingPosition = position;
        Intent intent = new Intent(MainActivity.this, TambahCell.class);
        intent.putExtra("name", recyclingArrayList.get(position).getName());
        intent.putExtra("type", recyclingArrayList.get(position).getType());
        formLauncher.launch(intent);
    }
}