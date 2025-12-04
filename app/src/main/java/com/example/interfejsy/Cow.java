package com.example.interfejsy;

import android.content.Context;
import android.media.MediaPlayer;

public class Cow implements Animal {
    @Override
    public String getName() {
        return "Krowa";
    }

    @Override
    public int getImageResId() {
        return R.drawable.cow;
    }

    @Override
    public int getSoundResId() {
        return R.raw.cow;
    }

    @Override
    public void makeSound(Context context) {
        MediaPlayer mp = MediaPlayer.create(context, getSoundResId());
        mp.start();
    }
}
