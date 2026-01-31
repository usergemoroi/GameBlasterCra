package com.eternal.xdsdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GamesAdapter extends RecyclerView.Adapter<GamesAdapter.GameViewHolder> {
    private List<GameInfo> games;
    
    public GamesAdapter(List<GameInfo> games) {
        this.games = games;
    }
    
    @NonNull
    @Override
    public GameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_game, parent, false);
        return new GameViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull GameViewHolder holder, int position) {
        GameInfo game = games.get(position);
        holder.gameName.setText(game.getName());
        holder.gamePackage.setText(game.getPackageName());
        holder.statusIcon.setImageResource(
            game.isInstalled() ? R.drawable.ic_check : R.drawable.ic_cross
        );
    }
    
    @Override
    public int getItemCount() {
        return games.size();
    }
    
    static class GameViewHolder extends RecyclerView.ViewHolder {
        TextView gameName;
        TextView gamePackage;
        ImageView statusIcon;
        
        GameViewHolder(@NonNull View itemView) {
            super(itemView);
            gameName = itemView.findViewById(R.id.game_name);
            gamePackage = itemView.findViewById(R.id.game_package);
            statusIcon = itemView.findViewById(R.id.status_icon);
        }
    }
}
