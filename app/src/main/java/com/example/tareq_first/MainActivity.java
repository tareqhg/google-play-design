package com.example.tareq_first;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<AppModel> appList;
    AppAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.appRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        appList = new ArrayList<>();
        appList.add(new AppModel(R.drawable.block_blast, "Block Blast!", "Puzzle • Block • Casual • Offline", "4.5 ★", "161 MB"));
        appList.add(new AppModel(R.drawable.vita_mahjong, "Vita Mahjong", "Board • Puzzle • Mahjong solitaire", "4.6 ★", "142 MB"));
        appList.add(new AppModel(R.drawable.jigsolitaire, "Jigsolitaire", "Puzzle", "4.3 ★", "71 MB"));
        appList.add(new AppModel(R.drawable.tile_explorer, "Tile Explorer - Triple Match", "Puzzle • Match 3 • Casual • Offline", "4.5 ★", "100 MB"));
        appList.add(new AppModel(R.drawable.water_match, "Water Match™ – ASMR Water Sort", "Casual", "4.7 ★", "174 MB"));
        appList.add(new AppModel(R.drawable.roblox, "Roblox", "Adventure • Simulation • Sandbox", "4.4 ★", "200 MB"));
        appList.add(new AppModel(R.drawable.happy_color, "Happy Color®: Colouring Game", "Casual • Coloring", "4.6 ★", "150 MB"));


        adapter = new AppAdapter(appList);
        recyclerView.setAdapter(adapter);
    }
}