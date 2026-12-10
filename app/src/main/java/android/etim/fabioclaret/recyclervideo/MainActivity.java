package android.etim.fabioclaret.recyclervideo;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.recyclerview.widget.LinearLayoutManager; // <-- Import necessário
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList; // <-- Import necessário
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private VideoAdapter adapter;
    private List<VideoItem> videolist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewVideos);

        // 1. Definir o LayoutManager (Ex: LinearLayoutManager para lista vertical)
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 2. Inicializar a lista e adicionar alguns itens de teste (mock)
        videolist = new ArrayList<>();
        videolist.add(new VideoItem("Video1 - Shorts"  ,"0jmoHZE07DU"));
        videolist.add(new VideoItem("Video2 - Exemplo" ,"dQw4w9WgXcQ"));
        videolist.add(new VideoItem("Video3 - Tutorial","l0PXo6XzDkI"));
        videolist.add(new VideoItem("Video4 - Chopin"  ,"bc_U9kOy9LI"));


        // 3. Criar e configurar o adaptador
        adapter = new VideoAdapter(this, videolist);
        recyclerView.setAdapter(adapter);
    }
}