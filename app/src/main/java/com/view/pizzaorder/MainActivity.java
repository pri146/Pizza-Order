package com.view.pizzaorder;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editName, editQuantity;
    RadioGroup sizeGroup;
    CheckBox checkCheese, checkOlives, checkPeppers, checkMushrooms, checkCorn, checkOnion, checkpepproni;
    Button buttonOrder;
    TextView textSummary;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
                editName = findViewById(R.id.editName);
                editQuantity = findViewById(R.id.editQuantity);
                sizeGroup = findViewById(R.id.sizeGroup);
                checkCheese = findViewById(R.id.checkCheese);
                checkOlives = findViewById(R.id.checkOlives);
                checkPeppers = findViewById(R.id.checkPeppers);
                checkCorn = findViewById(R.id.checkCorn);
                checkOnion = findViewById(R.id.checkOnions);
                checkpepproni = findViewById(R.id.checkPepperoni);
                checkMushrooms = findViewById(R.id.checkMushrooms);
                buttonOrder = findViewById(R.id.buttonOrder);
                textSummary = findViewById(R.id.textSummary);

                buttonOrder.setOnClickListener(v -> {

                    String name = editName.getText().toString().trim();
                    String quantityText = editQuantity.getText().toString().trim();
                    int quantity = quantityText.isEmpty() ? 1 : Integer.parseInt(quantityText);
                    int selectedSizeId = sizeGroup.getCheckedRadioButtonId();
                    String size = "Unknown";
                    if (selectedSizeId != -1) {
                        RadioButton selectedSize = findViewById(selectedSizeId);
                        size = selectedSize.getText().toString();
                    }
                    StringBuilder toppings = new StringBuilder();
                    if (checkCheese.isChecked()) toppings.append("Extra Cheese, ");
                    if (checkOlives.isChecked()) toppings.append("Olives, ");
                    if (checkPeppers.isChecked()) toppings.append("Bell Peppers, ");
                    if (checkMushrooms.isChecked()) toppings.append("Mushrooms, ");
                    if (checkCorn.isChecked()) toppings.append("Corn, ");
                    if (checkOnion.isChecked()) toppings.append("Onion, ");
                    if (checkpepproni.isChecked()) toppings.append("pepproni, ");
                    if (toppings.length() > 0) {
                        toppings.setLength(toppings.length() - 2);
                    } else {
                        toppings.append("None");
                    }


                    String summary= null;
                    textSummary.setText(summary);
                     summary = "Order bill:\n\n" +
                            "Name: " + name + "\n" +
                            "Size: " + size + "\n" +
                            "Toppings: " + toppings + "\n" +
                            "Quantity: " + quantity + "\n\n" +
                            "Thank you for your order! ";
                    textSummary.setText(summary);


                });


            }
        }


