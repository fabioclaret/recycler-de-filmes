package android.etim.fabioclaret.recyclervideo;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    private Context context;
    private List<VideoItem> videoList;

    public VideoAdapter(Context context, List<VideoItem> videoList) {
        this.context = context;
        this.videoList = videoList;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        VideoItem video = videoList.get(position);
        holder.txtTitle.setText(video.getTitle());

        // Carregar a miniatura do YouTube usando Glide
        String thumbnailUrl = "https://img.youtube.com/vi/" + video.getVideoId() + "/hqdefault.jpg";
        Glide.with(context)
                .load(thumbnailUrl)
                .into(holder.imgThumbnail);

        holder.itemView.setOnClickListener(v -> {
            try {
                // Tenta abrir direto no app do YouTube
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:" + video.getVideoId()));
                context.startActivity(intent);
            } catch (Exception e) {
                // Se o app do YouTube não estiver instalado, abre no navegador
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=" + video.getVideoId()));
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount(){
        return videoList.size();
    }

    public static class VideoViewHolder extends RecyclerView.ViewHolder{
        TextView txtTitle;
        ImageView imgThumbnail;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            imgThumbnail = itemView.findViewById(R.id.imgThumbnail);
        }
    }
}
