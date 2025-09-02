package com.gandaki.piratearhunt.utils;

import android.os.Handler;
import android.widget.TextView;

public class TypewriterEffect {
    private Handler handler;
    private Runnable typewriterRunnable;
    private boolean isAnimating = false;

    public TypewriterEffect() {
        handler = new Handler();
    }

    public void animateText(TextView textView, String text, long delayMillis, Runnable onComplete) {
        if (isAnimating) {
            stopAnimation();
        }

        textView.setText("");
        isAnimating = true;

        typewriterRunnable = new Runnable() {
            private int index = 0;

            @Override
            public void run() {
                if (index < text.length() && isAnimating) {
                    textView.append(String.valueOf(text.charAt(index)));
                    index++;
                    handler.postDelayed(this, delayMillis);
                } else {
                    isAnimating = false;
                    if (onComplete != null) {
                        onComplete.run();
                    }
                }
            }
        };

        handler.post(typewriterRunnable);
    }

    public void animateText(TextView textView, String text, long delayMillis) {
        animateText(textView, text, delayMillis, null);
    }

    public void stopAnimation() {
        if (typewriterRunnable != null) {
            handler.removeCallbacks(typewriterRunnable);
        }
        isAnimating = false;
    }

    public boolean isAnimating() {
        return isAnimating;
    }

    public void skipAnimation(TextView textView, String text, Runnable onComplete) {
        stopAnimation();
        textView.setText(text);
        if (onComplete != null) {
            onComplete.run();
        }
    }
}