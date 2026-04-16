package com.example.istreamapp;

// These imports are needed for views
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

// These imports are needed for RecyclerView
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// This adapter shows the saved playlist videos
public class PlaylistAdapter extends RecyclerView.Adapter<PlaylistAdapter.PlaylistViewHolder> {

    // This list stores all playlist videos
    List<PlaylistVideo> playlistList;

    // This stores the click listener
    OnPlaylistClickListener listener;

    // This constructor receives the list and listener
    public PlaylistAdapter(List<PlaylistVideo> playlistList, OnPlaylistClickListener listener) {
        this.playlistList = playlistList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PlaylistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        // This loads playlist_item.xml for each row
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.playlist_item, parent, false);

        return new PlaylistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaylistViewHolder holder, int position) {

        // This gets the current playlist video
        PlaylistVideo playlistVideo = playlistList.get(position);

        // This shows the URL
        holder.url_value.setText(playlistVideo.videoUrl);

        // This runs when the item is clicked
        holder.itemView.setOnClickListener(v -> listener.onPlaylistClick(playlistVideo.videoUrl));
    }

    @Override
    public int getItemCount() {

        // This returns the total number of items
        return playlistList.size();
    }

    // This ViewHolder stores the row views
    public static class PlaylistViewHolder extends RecyclerView.ViewHolder {

        // This variable stores the row view
        TextView url_value;

        public PlaylistViewHolder(@NonNull View itemView) {
            super(itemView);

            // This line connects the view to the XML id
            url_value = itemView.findViewById(R.id.url_value);
        }
    }
}