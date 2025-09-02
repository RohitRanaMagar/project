package com.gandaki.piratearhunt.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.gandaki.piratearhunt.R;
import com.gandaki.piratearhunt.models.Chapter;
import java.util.List;

public class ChapterAdapter extends RecyclerView.Adapter<ChapterAdapter.ChapterViewHolder> {
    private List<Chapter> chapters;
    private OnChapterClickListener listener;

    public interface OnChapterClickListener {
        void onChapterClick(Chapter chapter);
    }

    public ChapterAdapter(List<Chapter> chapters, OnChapterClickListener listener) {
        this.chapters = chapters;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ChapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_chapter, parent, false);
        return new ChapterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChapterViewHolder holder, int position) {
        Chapter chapter = chapters.get(position);
        holder.bind(chapter);
    }

    @Override
    public int getItemCount() {
        return chapters.size();
    }

    class ChapterViewHolder extends RecyclerView.ViewHolder {
        private TextView titleText, objectiveText, statusText, difficultyText;
        private ImageView chapterIcon, lockIcon, arIcon;
        private ProgressBar progressBar;
        private View itemView;

        public ChapterViewHolder(@NonNull View itemView) {
            super(itemView);
            this.itemView = itemView;
            titleText = itemView.findViewById(R.id.chapterTitleText);
            objectiveText = itemView.findViewById(R.id.chapterObjectiveText);
            statusText = itemView.findViewById(R.id.chapterStatusText);
            difficultyText = itemView.findViewById(R.id.chapterDifficultyText);
            chapterIcon = itemView.findViewById(R.id.chapterIcon);
            lockIcon = itemView.findViewById(R.id.lockIcon);
            arIcon = itemView.findViewById(R.id.arIcon);
            progressBar = itemView.findViewById(R.id.chapterProgressBar);
        }

        public void bind(Chapter chapter) {
            titleText.setText(chapter.getTitle());
            objectiveText.setText(chapter.getObjective());
            statusText.setText(chapter.getStatusText());
            
            // Set difficulty stars
            String difficulty = "★".repeat(chapter.getDifficultyLevel()) + 
                              "☆".repeat(5 - chapter.getDifficultyLevel());
            difficultyText.setText(difficulty);

            // Show/hide elements based on chapter state
            if (chapter.isUnlocked()) {
                lockIcon.setVisibility(View.GONE);
                itemView.setAlpha(1.0f);
                itemView.setEnabled(true);
            } else {
                lockIcon.setVisibility(View.VISIBLE);
                itemView.setAlpha(0.5f);
                itemView.setEnabled(false);
            }

            // Show AR icon if chapter has AR component
            arIcon.setVisibility(chapter.hasARComponent() ? View.VISIBLE : View.GONE);

            // Set progress bar
            if (chapter.isInProgress()) {
                progressBar.setVisibility(View.VISIBLE);
                progressBar.setProgress(chapter.getProgressPercentage());
            } else {
                progressBar.setVisibility(View.GONE);
            }

            // Set click listener
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onChapterClick(chapter);
                }
            });

            // Set chapter icon based on completion status
            if (chapter.isCompleted()) {
                chapterIcon.setImageResource(R.drawable.ic_chapter_completed);
            } else if (chapter.isInProgress()) {
                chapterIcon.setImageResource(R.drawable.ic_chapter_in_progress);
            } else if (chapter.isUnlocked()) {
                chapterIcon.setImageResource(R.drawable.ic_chapter_available);
            } else {
                chapterIcon.setImageResource(R.drawable.ic_chapter_locked);
            }
        }
    }
}