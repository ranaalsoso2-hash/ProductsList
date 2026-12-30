
package com.example.productslist.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.productslist.data.dao.ProductDao;
import com.example.productslist.data.entity.Product;

@Database(entities = {Product.class}, version = 1, exportSchema = false)
public abstract class ProductDatabase extends RoomDatabase {

    public abstract ProductDao productDao();

    private static volatile ProductDatabase INSTANCE;

    public static ProductDatabase getInstance(Context context) {

        if (INSTANCE == null) {

            synchronized (ProductDatabase.class) {

                if (INSTANCE == null) {

                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            ProductDatabase.class,
                            "products_database"
                    ).build();

                }
            }
        }

        return INSTANCE;
    }
}
