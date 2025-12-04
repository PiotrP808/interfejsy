package com.example.interfejsy;

import android.content.Context;

public interface Animal {
    String getName();
    int getImageResId();
    int getSoundResId();
    void makeSound(Context context);
}


