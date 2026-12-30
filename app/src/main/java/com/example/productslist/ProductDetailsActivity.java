
package com.example.productslist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.productslist.data.entity.Product;
import com.example.productslist.viewmodel.ProductViewModel;

public class ProductDetailsActivity extends AppCompatActivity {

    private TextView tvDetailName, tvDetailDescription, tvDetailPrice;
    private ImageView ivDetailProduct;
    private ProductViewModel productViewModel;

    private int productId;
    private String productName;
    private String productDescription;
    private double productPrice;
    private int productImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        tvDetailName = findViewById(R.id.tvDetailName);
        tvDetailDescription = findViewById(R.id.tvDetailDescription);
        tvDetailPrice = findViewById(R.id.tvDetailPrice);
        ivDetailProduct = findViewById(R.id.ivDetailProduct);

        Button btnEditProduct = findViewById(R.id.btnEditProduct);
        Button btnDeleteProduct = findViewById(R.id.btnDeleteProduct);
        Button btnShareProduct = findViewById(R.id.btnShareProduct);

        productViewModel = new ViewModelProvider(this)
                .get(ProductViewModel.class);

        productId = getIntent().getIntExtra("product_id", -1);
        productName = getIntent().getStringExtra("product_name");
        productDescription = getIntent().getStringExtra("product_description");
        productPrice = getIntent().getDoubleExtra("product_price", 0);
        productImage = getIntent().getIntExtra("product_image", 0);

        tvDetailName.setText(productName);
        tvDetailDescription.setText(productDescription);
        tvDetailPrice.setText("$" + productPrice);

        if (productImage != 0) {
            ivDetailProduct.setImageResource(productImage);
        }

        btnEditProduct.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ProductDetailsActivity.this,
                    AddEditProductActivity.class
            );

            intent.putExtra("product_id", productId);
            intent.putExtra("product_name", productName);
            intent.putExtra("product_description", productDescription);
            intent.putExtra("product_price", productPrice);
            intent.putExtra("product_image", productImage);

            startActivity(intent);
            finish();
        });

        btnDeleteProduct.setOnClickListener(v -> showDeleteDialog());

        btnShareProduct.setOnClickListener(v -> shareProduct());
    }

    private void showDeleteDialog() {

        new AlertDialog.Builder(this)
                .setTitle("Delete Product")
                .setMessage("Are you sure you want to delete this product?")
                .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                .setPositiveButton("Delete", (dialog, which) -> {

                    Product product = new Product(
                            productName,
                            productDescription,
                            productPrice,
                            productImage
                    );

                    product.setId(productId);
                    productViewModel.delete(product);

                    Toast.makeText(this,
                            "Product deleted successfully",
                            Toast.LENGTH_SHORT).show();

                    finish();
                })
                .show();
    }

    private void shareProduct() {

        String shareText =
                "Product: " + productName +
                        "\nDescription: " + productDescription +
                        "\nPrice: $" + productPrice;

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

        startActivity(Intent.createChooser(
                shareIntent,
                "Share Product"
        ));
    }
}

