package com.UASPraktikumSeluler.InputDataHimatif;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity
{
    private ImageView recycleImage;
    private TextView recycleText;

    OpsiMenu selectedOpsiMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.detail_opsi);

        setUpViews();
        getOpsiMenu();
    }

    private void setUpViews()
    {
        recycleImage = (ImageView) findViewById(R.id.recycleDetailImage);
        recycleText = (TextView) findViewById(R.id.recycleDetailText);
    }

    private void getOpsiMenu()
    {
        Intent prevIntent = getIntent();
        int position = prevIntent.getIntExtra("position",0);
        selectedOpsiMenu = MainActivity.recyclingArrayList.get(position);
        recycleImage.setImageResource(selectedOpsiMenu.getImage());
        recycleText.setText(selectedOpsiMenu.getName());
    }
}