
package com.example.dymsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

public class EditCartItemActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "cart_item_name";
    public static final String EXTRA_PRICE = "cart_item_price";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_cart_item);

        MaterialToolbar toolbar =
                findViewById(R.id.toolbarEditCartItem);

        EditText editName =
                findViewById(R.id.editCartItemName);

        EditText editPrice =
                findViewById(R.id.editCartItemPrice);

        MaterialButton buttonSave =
                findViewById(R.id.buttonSaveCartItem);

        // Кнопка возврата
        toolbar.setNavigationIcon(
                android.R.drawable.ic_media_previous
        );

        toolbar.setNavigationOnClickListener(v -> finish());

        // Получаем исходные данные товара
        Intent intent = getIntent();

        String name = intent.getStringExtra(EXTRA_NAME);
        double price = intent.getDoubleExtra(EXTRA_PRICE, 0);

        editName.setText(name);
        editPrice.setText(
                String.format(java.util.Locale.US, "%.0f", price)
        );

        // Сохранение изменений
        buttonSave.setOnClickListener(v -> {

            String newName =
                    editName.getText().toString().trim();

            String priceText =
                    editPrice.getText().toString()
                            .trim()
                            .replace(",", ".");

            if (newName.isEmpty()) {
                editName.setError("Введите название товара");
                editName.requestFocus();
                return;
            }

            if (priceText.isEmpty()) {
                editPrice.setError("Введите цену");
                editPrice.requestFocus();
                return;
            }

            double newPrice;

            try {
                newPrice = Double.parseDouble(priceText);
            } catch (NumberFormatException e) {
                editPrice.setError("Некорректная цена");
                editPrice.requestFocus();
                return;
            }

            if (Double.isNaN(newPrice)
                    || Double.isInfinite(newPrice)
                    || newPrice < 0) {

                editPrice.setError("Цена не может быть отрицательной");
                editPrice.requestFocus();
                return;
            }

            Intent result = new Intent();

            result.putExtra(EXTRA_NAME, newName);
            result.putExtra(EXTRA_PRICE, newPrice);

            setResult(RESULT_OK, result);
            finish();
        });
    }
}
