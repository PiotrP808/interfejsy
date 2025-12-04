package com.example.interfejsy;

import android.content.Context;
import android.media.MediaPlayer;

public class Cat implements Animal {
    @Override
    public String getName() {
        return "Kot";
    }

    @Override
    public int getImageResId() {
        return R.drawable.cat;
    }

    @Override
    public int getSoundResId() {
        return R.raw.cat;
    }

    @Override
    public void makeSound(Context context) {
        MediaPlayer mp = MediaPlayer.create(context, getSoundResId());
        mp.start();
    }
}
