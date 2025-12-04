package com.example.interfejsy;

import android.content.Context;
import android.media.MediaPlayer;

public class Dog implements Animal {
    @Override
    public String getName() {
        return "Pies";
    }

    @Override
    public int getImageResId() {
        return R.drawable.dog;
    }

    @Override
    public int getSoundResId() {
        return R.raw.dog;
    }

    @Override
    public void makeSound(Context context) {
        MediaPlayer mp = MediaPlayer.create(context, getSoundResId());
        mp.start();
    }
}
