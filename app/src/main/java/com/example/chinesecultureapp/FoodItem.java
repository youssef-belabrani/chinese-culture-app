package com.example.chinesecultureapp;

public class FoodItem {
    private final int nameResId;        // string resource id for name
    private final int descResId;        // string resource id for description
    private final int imageResId;       // drawable resource id for image
    private final int thumbResId;       // drawable resource id for thumbnail

    public FoodItem(int nameResId, int descResId, int imageResId, int thumbResId) {
        this.nameResId = nameResId;
        this.descResId = descResId;
        this.imageResId = imageResId;
        this.thumbResId = thumbResId;
    }

    public int getNameResId()  { return nameResId; }
    public int getDescResId()  { return descResId; }
    public int getImageResId() { return imageResId; }
    public int getThumbResId() { return thumbResId; }
}
