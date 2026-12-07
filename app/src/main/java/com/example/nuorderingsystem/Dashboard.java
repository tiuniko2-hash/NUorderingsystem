package com.example.nuorderingsystem;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.MotionEvent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Dashboard extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "extra_username";

    private int burgerQty = 0;
    private int friesQty = 0;
    private int icedTeaQty = 0;
    private int chickenQty = 0;

    private static final int PRICE_BURGER = 65;
    private static final int PRICE_FRIES = 45;
    private static final int PRICE_ICED_TEA = 35;
    private static final int PRICE_CHICKEN = 75;

    private TextView tvBurgerQty, tvFriesQty, tvIcedTeaQty, tvChickenQty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        tvBurgerQty = findViewById(R.id.tvBurgerQty);
        tvFriesQty = findViewById(R.id.tvFriesQty);
        tvIcedTeaQty = findViewById(R.id.tvIcedTeaQty);
        tvChickenQty = findViewById(R.id.tvChickenQty);

        Button btnBurgerMinus = findViewById(R.id.btnBurgerMinus);
        Button btnBurgerPlus = findViewById(R.id.btnBurgerPlus);
        Button btnFriesMinus = findViewById(R.id.btnFriesMinus);
        Button btnFriesPlus = findViewById(R.id.btnFriesPlus);
        Button btnIcedTeaMinus = findViewById(R.id.btnIcedTeaMinus);
        Button btnIcedTeaPlus = findViewById(R.id.btnIcedTeaPlus);
        Button btnChickenMinus = findViewById(R.id.btnChickenMinus);
        Button btnChickenPlus = findViewById(R.id.btnChickenPlus);

        Button btnViewOrder = findViewById(R.id.btnViewOrder);

        addYellowPressedState(btnBurgerMinus, android.R.color.transparent);
        addYellowPressedState(btnBurgerPlus, android.R.color.transparent);
        addYellowPressedState(btnFriesMinus, android.R.color.transparent);
        addYellowPressedState(btnFriesPlus, android.R.color.transparent);
        addYellowPressedState(btnIcedTeaMinus, android.R.color.transparent);
        addYellowPressedState(btnIcedTeaPlus, android.R.color.transparent);
        addYellowPressedState(btnChickenMinus, android.R.color.transparent);
        addYellowPressedState(btnChickenPlus, android.R.color.transparent);
        addYellowPressedState(btnViewOrder, R.color.nu_blue);

        String username = getIntent().getStringExtra(EXTRA_USERNAME);
        if (username == null || username.trim().isEmpty()) {
            username = getIntent().getStringExtra("username");
        }
        if (username == null || username.trim().isEmpty()) {
            username = "User";
        }

        tvWelcomeUser.setText(getString(R.string.welcome_greeting, username));
        final String customerUsername = username;

        // Burger listeners
        btnBurgerPlus.setOnClickListener(v -> {
            burgerQty++;
            tvBurgerQty.setText(String.valueOf(burgerQty));
        });

        btnBurgerMinus.setOnClickListener(v -> {
            if (burgerQty > 0) {
                burgerQty--;
                tvBurgerQty.setText(String.valueOf(burgerQty));
            }
        });

        // Fries listeners
        btnFriesPlus.setOnClickListener(v -> {
            friesQty++;
            tvFriesQty.setText(String.valueOf(friesQty));
        });
        btnFriesMinus.setOnClickListener(v -> {
            if (friesQty > 0) {
                friesQty--;
                tvFriesQty.setText(String.valueOf(friesQty));
            }
        });

        // Iced Tea listeners
        btnIcedTeaPlus.setOnClickListener(v -> {
            icedTeaQty++;
            tvIcedTeaQty.setText(String.valueOf(icedTeaQty));
        });
        btnIcedTeaMinus.setOnClickListener(v -> {
            if (icedTeaQty > 0) {
                icedTeaQty--;
                tvIcedTeaQty.setText(String.valueOf(icedTeaQty));
            }
        });

        // Chicken listeners
        btnChickenPlus.setOnClickListener(v -> {
            chickenQty++;
            tvChickenQty.setText(String.valueOf(chickenQty));
        });
        btnChickenMinus.setOnClickListener(v -> {
            if (chickenQty > 0) {
                chickenQty--;
                tvChickenQty.setText(String.valueOf(chickenQty));
            }
        });

        // View Order Button
        btnViewOrder.setOnClickListener(v -> openOrderSummary(customerUsername));

    }

    private void addYellowPressedState(Button button, int normalTintResource) {
        button.setOnTouchListener((view, event) -> {
            int action = event.getAction();
            if (action == MotionEvent.ACTION_DOWN) {
                button.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.nu_gold)));
            } else if (action == MotionEvent.ACTION_UP) {
                button.setBackgroundTintList(
                        ColorStateList.valueOf(getColor(normalTintResource))
                );
                button.performClick();
            } else if (action == MotionEvent.ACTION_CANCEL) {
                button.setBackgroundTintList(
                        ColorStateList.valueOf(getColor(normalTintResource))
                );
            }
            return true;
        });
    }

    private void openOrderSummary(String username) {
        if (burgerQty == 0 && friesQty == 0 && icedTeaQty == 0 && chickenQty == 0) {
            Toast.makeText(this, "Your cart is empty. Please select items to order.", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder orderItems = new StringBuilder();
        int totalAmount = 0;

        if (burgerQty > 0) {
            int subtotal = burgerQty * PRICE_BURGER;
            totalAmount += subtotal;
            orderItems.append("Burger x").append(burgerQty)
                    .append(" = ₱").append(subtotal).append("\n");
        }
        if (friesQty > 0) {
            int subtotal = friesQty * PRICE_FRIES;
            totalAmount += subtotal;
            orderItems.append("Fries x").append(friesQty)
                    .append(" = ₱").append(subtotal).append("\n");
        }
        if (icedTeaQty > 0) {
            int subtotal = icedTeaQty * PRICE_ICED_TEA;
            totalAmount += subtotal;
            orderItems.append("Iced Tea x").append(icedTeaQty)
                    .append(" = ₱").append(subtotal).append("\n");
        }
        if (chickenQty > 0) {
            int subtotal = chickenQty * PRICE_CHICKEN;
            totalAmount += subtotal;
            orderItems.append("Chicken x").append(chickenQty)
                    .append(" = ₱").append(subtotal).append("\n");
        }

        Intent intent = new Intent(Dashboard.this, OrderSummay.class);
        intent.putExtra(OrderSummay.EXTRA_ORDER_ITEMS, orderItems.toString().trim());
        intent.putExtra(OrderSummay.EXTRA_TOTAL_AMOUNT, totalAmount);
        intent.putExtra(OrderSummay.EXTRA_CUSTOMER, username);
        startActivity(intent);
    }
}