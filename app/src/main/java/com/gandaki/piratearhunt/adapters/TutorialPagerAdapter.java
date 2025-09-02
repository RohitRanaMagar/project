package com.gandaki.piratearhunt.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gandaki.piratearhunt.R;

public class TutorialPagerAdapter extends RecyclerView.Adapter<TutorialPagerAdapter.TutorialViewHolder> {
    
    private Context context;
    private TutorialPage[] pages;

    public TutorialPagerAdapter(Context context) {
        this.context = context;
        initializeTutorialPages();
    }

    private void initializeTutorialPages() {
        pages = new TutorialPage[]{
            new TutorialPage(
                "🏴‍☠️ Welcome to Pirate AR Hunt!",
                "Ahoy, matey! Welcome to the ultimate treasure hunting adventure at Gandaki University. You'll explore the campus, find hidden treasures, and compete with your crew!",
                "• One Piece themed AR adventure\n• Real campus exploration\n• Multiplayer treasure hunting\n• Weather-enhanced gameplay",
                R.drawable.tutorial_welcome
            ),
            new TutorialPage(
                "👥 Multiplayer Setup",
                "Create or join a crew for your treasure hunting adventure. Two pirates can team up to explore the campus together!",
                "• Enter your pirate name\n• Create new adventure (Player 1)\n• Join crew (Player 2)\n• Real-time synchronization",
                R.drawable.tutorial_multiplayer
            ),
            new TutorialPage(
                "🗺️ Campus Map Navigation",
                "Use the treasure map to navigate Gandaki University. All building locations and the playable area are clearly marked!",
                "• 8 building locations with treasures\n• MalMul special area (20m radius)\n• Playable area boundary\n• Interactive building markers",
                R.drawable.tutorial_map
            ),
            new TutorialPage(
                "📱 AR Treasure Hunting",
                "Walk within 10 meters of buildings to discover AR treasure chests. Point your camera around to find and collect them!",
                "• Get within 10m of buildings\n• Treasures spawn automatically\n• Tap chests to collect them\n• Real-time crew synchronization",
                R.drawable.tutorial_ar
            ),
            new TutorialPage(
                "🌤️ Weather & Chat Features",
                "Weather conditions affect treasure bonuses! Use team chat to coordinate with your crew mate during the hunt.",
                "• Rainy weather: +50% bonus\n• Clear weather: +20% bonus\n• Team chat with pirate themes\n• Real-time message sync",
                R.drawable.tutorial_features
            ),
            new TutorialPage(
                "⚓ Ready to Sail!",
                "You're ready for the ultimate pirate adventure! Remember: teamwork, exploration, and precision are key to success.",
                "• Explore all 8 campus buildings\n• Work together with your crew\n• Collect as many treasures as possible\n• May fair winds guide you!",
                R.drawable.tutorial_ready
            )
        };
    }

    @NonNull
    @Override
    public TutorialViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.tutorial_page_item, parent, false);
        return new TutorialViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TutorialViewHolder holder, int position) {
        TutorialPage page = pages[position];
        holder.titleText.setText(page.title);
        holder.descriptionText.setText(page.description);
        holder.featuresText.setText(page.features);
        holder.imageView.setImageResource(page.imageResource);
    }

    @Override
    public int getItemCount() {
        return pages.length;
    }

    static class TutorialViewHolder extends RecyclerView.ViewHolder {
        TextView titleText, descriptionText, featuresText;
        ImageView imageView;

        public TutorialViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.tutorialTitle);
            descriptionText = itemView.findViewById(R.id.tutorialDescription);
            featuresText = itemView.findViewById(R.id.tutorialFeatures);
            imageView = itemView.findViewById(R.id.tutorialImage);
        }
    }

    private static class TutorialPage {
        String title;
        String description;
        String features;
        int imageResource;

        TutorialPage(String title, String description, String features, int imageResource) {
            this.title = title;
            this.description = description;
            this.features = features;
            this.imageResource = imageResource;
        }
    }
}