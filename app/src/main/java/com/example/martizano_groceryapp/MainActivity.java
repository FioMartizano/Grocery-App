package com.example.martizano_groceryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> items = new ArrayList<>();
    ArrayList<Integer> price = new ArrayList<>();

    EditText itemName,itemPrice;
    TextView itemDisplay, totalDisplay;
    Button addBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        itemName = (EditText) findViewById((R.id.edit_item));
        itemPrice = (EditText) findViewById((R.id.edit_price));

        itemDisplay = (TextView) findViewById((R.id.txt_Display));
        totalDisplay = (TextView) findViewById((R.id.txt_Total));

        addBtn = (Button) findViewById((R.id.btn_Add));
    }

    public void onClickAdd(View view) {
        String name = itemName.getText().toString().trim();
        String priceText = itemPrice.getText().toString().trim();

        if (name.isEmpty() || priceText.isEmpty()) {
            Toast.makeText(MainActivity.this, "Please enter Item Name and Price!", Toast.LENGTH_SHORT).show();
            return;
        }

        items.add(name);
        price.add(Integer.parseInt(priceText));

        String currentText= itemDisplay.getText().toString();
        itemDisplay.setText(currentText + name + "   ₱"  +priceText +"\n");

        //total
        int total = calcuTotal();
        totalDisplay.setText("Total: ₱" + total);


        itemName.setText("");
        itemPrice.setText("");

    }

    private int calcuTotal(){
        int total = 0;
        for (int p:price){
            total += p;
        }
        return total;
    }
}