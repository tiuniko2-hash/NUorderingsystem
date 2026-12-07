package com.example.nuorderingsystem;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class Shareorder extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_shareorder);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialButton chooseAppButton = findViewById(R.id.optionChooseApp);
        MaterialButton messagesButton = findViewById(R.id.optionMessages);
        MaterialButton emailButton = findViewById(R.id.optionEmail);
        MaterialButton otherAppsButton = findViewById(R.id.optionOtherApps);

        MaterialButton[] appButtons = {
                chooseAppButton,
                messagesButton,
                emailButton,
                otherAppsButton
        };

        String orderText = createOrderText();

        chooseAppButton.setOnClickListener(view -> {
            selectOption(chooseAppButton, appButtons);
            shareWithCompatibleApps(orderText);
        });
        messagesButton.setOnClickListener(view -> {
            selectOption(messagesButton, appButtons);
            shareByMessage(orderText);
        });
        emailButton.setOnClickListener(view -> {
            selectOption(emailButton, appButtons);
            shareByEmail(orderText);
        });
        otherAppsButton.setOnClickListener(view -> {
            selectOption(otherAppsButton, appButtons);
            shareWithCompatibleApps(orderText);
        });
    }

    private String createOrderText() {
        String items = getIntent().getStringExtra(OrderSummay.EXTRA_ORDER_ITEMS);
        String customer = getIntent().getStringExtra(OrderSummay.EXTRA_CUSTOMER);
        int total = getIntent().getIntExtra(OrderSummay.EXTRA_TOTAL_AMOUNT, 0);

        if (items == null || items.isEmpty()) {
            items = "Order details unavailable";
        }
        if (customer == null || customer.isEmpty()) {
            customer = "Customer";
        }

        return String.format(
                Locale.getDefault(),
                "Order for %1$s\n%2$s\nTotal: ₱%3$.2f",
                customer,
                items,
                (double) total
        );
    }

    private void shareByMessage(String orderText) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("smsto:"));
        intent.putExtra("sms_body", orderText);
        launchShareTarget(intent, "No messaging app is installed.");
    }

    private void shareByEmail(String orderText) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "NU Ordering System order");
        intent.putExtra(Intent.EXTRA_TEXT, orderText);
        launchShareTarget(intent, "No email app is installed.");
    }

    private void shareWithCompatibleApps(String orderText) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, orderText);
        try {
            startActivity(Intent.createChooser(intent, "Share order with"));
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, "No compatible apps are available.", Toast.LENGTH_SHORT).show();
        }
    }

    private void launchShareTarget(Intent intent, String unavailableMessage) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, unavailableMessage, Toast.LENGTH_SHORT).show();
            shareWithCompatibleApps(createOrderText());
        }
    }

    private void selectOption(
            MaterialButton selected,
            MaterialButton... options
    ) {
        for (MaterialButton option : options) {
            boolean isSelected = option == selected;
            int backgroundColor = getColor(isSelected ? R.color.nu_gold : R.color.nu_blue);
            int textColor = getColor(isSelected ? R.color.nu_blue : R.color.white);
            option.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            option.setTextColor(textColor);
        }
    }
}