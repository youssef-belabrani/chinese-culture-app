package com.example.chinesecultureapp;

import java.util.ArrayList;
import java.util.List;

public class FoodData {

    public static List<FoodItem> getItems() {
        List<FoodItem> list = new ArrayList<>();
        list.add(new FoodItem(R.string.food1_name, R.string.food1_desc, R.drawable.img_dimsum,   R.drawable.thumb_dimsum));
        list.add(new FoodItem(R.string.food2_name, R.string.food2_desc, R.drawable.img_hotpot,   R.drawable.thumb_hotpot));
        list.add(new FoodItem(R.string.food3_name, R.string.food3_desc, R.drawable.img_peking,   R.drawable.thumb_peking));
        list.add(new FoodItem(R.string.food4_name, R.string.food4_desc, R.drawable.img_noodles,  R.drawable.thumb_noodles));
        list.add(new FoodItem(R.string.food5_name, R.string.food5_desc, R.drawable.img_mapo,     R.drawable.thumb_mapo));
        list.add(new FoodItem(R.string.food6_name, R.string.food6_desc, R.drawable.img_dumplings,R.drawable.thumb_dumplings));
        list.add(new FoodItem(R.string.food7_name, R.string.food7_desc, R.drawable.img_tangyuan, R.drawable.thumb_tangyuan));
        list.add(new FoodItem(R.string.food8_name, R.string.food8_desc, R.drawable.img_mooncake, R.drawable.thumb_mooncake));
        return list;
    }
}
