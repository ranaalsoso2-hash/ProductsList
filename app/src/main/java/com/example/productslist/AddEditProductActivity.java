
package com.example.productslist;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.productslist.data.entity.Product;
import com.example.productslist.viewmodel.ProductViewModel;

public class AddEditProductActivity extends AppCompatActivity {

    private EditText etProductName, etProductDescription, etProductPrice;
    private TextView tvFormTitle;
    private ProductViewModel productViewModel;

    private int productId = -1;
    private int oldImageResId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_product);

        tvFormTitle = findViewById(R.id.tvFormTitle);
        etProductName = findViewById(R.id.etProductName);
        etProductDescription = findViewById(R.id.etProductDescription);
        etProductPrice = findViewById(R.id.etProductPrice);

        Button btnSaveProduct = findViewById(R.id.btnSaveProduct);

        productViewModel = new ViewModelProvider(this)
                .get(ProductViewModel.class);

        productId = getIntent().getIntExtra("product_id", -1);

        if (productId != -1) {

            tvFormTitle.setText("Edit Product");

            etProductName.setText(
                    getIntent().getStringExtra("product_name"));

            etProductDescription.setText(
                    getIntent().getStringExtra("product_description"));

            double price = getIntent().getDoubleExtra(
                    "product_price", 0);

            etProductPrice.setText(String.valueOf(price));

            oldImageResId = getIntent().getIntExtra(
                    "product_image", 0);

        } else {

            tvFormTitle.setText("Add New Product");
        }

        btnSaveProduct.setOnClickListener(v -> saveProduct());
    }

    private void saveProduct() {

        String name = etProductName.getText().toString().trim();
        String description = etProductDescription.getText().toString().trim();
        String priceText = etProductPrice.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            etProductName.setError("Please enter product name");
            return;
        }

        if (TextUtils.isEmpty(description)) {
            etProductDescription.setError("Please enter description");
            return;
        }

        if (TextUtils.isEmpty(priceText)) {
            etProductPrice.setError("Please enter product price");
            return;
        }

        double price;

        try {
            price = Double.parseDouble(priceText);

            if (price <= 0) {
                etProductPrice.setError("Price must be greater than zero");
                return;
            }

        } catch (NumberFormatException e) {
            etProductPrice.setError("Enter a valid price");
            return;
        }

        String lowerName = name.toLowerCase();

        int imageResId = oldImageResId;

        if (lowerName.contains("headphones")) {

            imageResId = R.drawable.headphones;

        } else if (lowerName.contains("mouse")) {

            imageResId = R.drawable.wireless_mouse;

        } else if (lowerName.contains("keyboard")) {

            imageResId = R.drawable.keyboard;

        } else if (lowerName.contains("speaker")) {

            imageResId = R.drawable.bluetooth_speaker;
        }

        Product product = new Product(
                name,
                description,
                price,
                imageResId
        );

        if (productId == -1) {

            productViewModel.insert(product);

            Toast.makeText(this,
                    "Product added successfully",
                    Toast.LENGTH_SHORT).show();

        } else {

            product.setId(productId);

            productViewModel.update(product);

            Toast.makeText(this,
                    "Product updated successfully",
                    Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}



