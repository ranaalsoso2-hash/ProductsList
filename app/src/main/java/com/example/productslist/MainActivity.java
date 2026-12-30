
package com.example.productslist;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productslist.adapter.ProductAdapter;
import com.example.productslist.data.entity.Product;
import com.example.productslist.viewmodel.ProductViewModel;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewProducts;
    private ProductAdapter productAdapter;
    private ProductViewModel productViewModel;
    private TextView tvEmpty;
    private Button btnToggleLayout;
    private SharedPreferences preferences;
    private boolean isGridView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        recyclerViewProducts = findViewById(R.id.recyclerViewProducts);
        tvEmpty = findViewById(R.id.tvEmpty);
        btnToggleLayout = findViewById(R.id.btnToggleLayout);

        Button btnAddProduct = findViewById(R.id.btnAddProduct);

        preferences = getSharedPreferences(
                "ProductPreferences", MODE_PRIVATE);

        isGridView = preferences.getBoolean("isGridView", false);

        productViewModel = new ViewModelProvider(this)
                .get(ProductViewModel.class);

        productAdapter = new ProductAdapter(product -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    ProductDetailsActivity.class
            );

            intent.putExtra("product_id", product.getId());
            intent.putExtra("product_name", product.getName());
            intent.putExtra("product_description", product.getDescription());
            intent.putExtra("product_price", product.getPrice());
            intent.putExtra("product_image", product.getImageResId());

            startActivity(intent);
        });

        updateLayout();

        productViewModel.getAllProducts().observe(this, products -> {

            productAdapter.setProducts(products);

            if (products == null || products.isEmpty()) {

                tvEmpty.setVisibility(TextView.VISIBLE);
                recyclerViewProducts.setVisibility(RecyclerView.GONE);

            } else {

                tvEmpty.setVisibility(TextView.GONE);
                recyclerViewProducts.setVisibility(RecyclerView.VISIBLE);
            }
        });

        btnAddProduct.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AddEditProductActivity.class
            );

            startActivity(intent);
        });

        btnToggleLayout.setOnClickListener(v -> {

            isGridView = !isGridView;

            preferences.edit()
                    .putBoolean("isGridView", isGridView)
                    .apply();

            updateLayout();
        });
    }

    private void updateLayout() {

        recyclerViewProducts.setAdapter(null);

        productAdapter.setGridView(isGridView);

        if (isGridView) {

            recyclerViewProducts.setLayoutManager(
                    new GridLayoutManager(this, 2));

            btnToggleLayout.setText("List View");

        } else {

            recyclerViewProducts.setLayoutManager(
                    new LinearLayoutManager(this));

            btnToggleLayout.setText("Grid View");
        }

        recyclerViewProducts.setAdapter(productAdapter);
    }
}
