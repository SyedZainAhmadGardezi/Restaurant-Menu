package com.example.myapplicationone;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.EdgeToEdge;

public class MainActivity extends AppCompatActivity {

    Button minuspizza, pluspizza, minusburger, plusburger, minusfries, plusfries, minussandwich, plussandwich, clear, ordernow;
    EditText pizzaquantity, burgerquantity, friesquantity, sandwichquantity,name,deliveryaddress;

    CheckBox pizzacheckbox,burgercheckbox,friescheckbox,sandwichcheckbox;

    RadioGroup radiobuttons1, radiobuttons2;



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

        Toast.makeText(this, "Welcome to MainActivity!", Toast.LENGTH_SHORT).show();


        minuspizza = findViewById(R.id.minuspizza);
        pluspizza = findViewById(R.id.pluspizza);
        minusburger = findViewById(R.id.minusburger);
        plusburger = findViewById(R.id.plusburger);
        minusfries = findViewById(R.id.minusfries);
        plusfries = findViewById(R.id.plusfries);
        minussandwich = findViewById(R.id.minussandwich);
        plussandwich = findViewById(R.id.plussandwich);
        pizzaquantity = findViewById(R.id.pizzaquantity);
        burgerquantity = findViewById(R.id.burgerquantity);
        friesquantity = findViewById(R.id.friesquantity);
        sandwichquantity = findViewById(R.id.sandwichquantity);
        pizzacheckbox=findViewById(R.id.pizzacheckbox);
        burgercheckbox=findViewById(R.id.burgercheckbox);
        friescheckbox=findViewById(R.id.friescheckbox);
        sandwichcheckbox=findViewById(R.id.sandwichcheckbox);
        name=findViewById(R.id.name);
        deliveryaddress=findViewById(R.id.deliveryaddress);
        clear=findViewById(R.id.clear);
        radiobuttons1=findViewById(R.id.radiobuttons1);
        radiobuttons2=findViewById(R.id.radiobuttons2);
        ordernow=findViewById(R.id.ordernow);
        updateMinusPizza();
        updateMinusBurger();
        updateMinusFries();
        updateMinusSandwich();

        ordernow.setOnClickListener(v -> {

            int pizzaQuantity = Integer.parseInt(pizzaquantity.getText().toString());
            int burgerQuantity = Integer.parseInt(burgerquantity.getText().toString());
            int friesQuantity = Integer.parseInt(friesquantity.getText().toString());
            int sandwichQuantity = Integer.parseInt(sandwichquantity.getText().toString());

            String n = name.getText().toString().trim();
            if (n.isEmpty()) {
                name.setError("Please enter your name");
                name.requestFocus();
                return;
            }


            int selectedId = radiobuttons1.getCheckedRadioButtonId();
            String orderType = "";
            String address = deliveryaddress.getText().toString().trim();

            if (selectedId == R.id.delivery) {
                orderType = "Delivery";

                if (address.isEmpty()) {
                    deliveryaddress.setError("Please enter delivery address");
                    deliveryaddress.requestFocus();
                    return;
                }

            } else if (selectedId == R.id.pickup) {
                orderType = "Pickup";
                address = "N/A";
                deliveryaddress.setText(address);
            }


            int paymentId = radiobuttons2.getCheckedRadioButtonId();
            String paymentMethod = "";
            if (paymentId == R.id.cash) {
                paymentMethod = "Cash";
            } else if (paymentId == R.id.card) {
                paymentMethod = "Card";
            }


            StringBuilder items = new StringBuilder();
            double totalBill = 0;

            if (pizzacheckbox.isChecked()) {
                int qty = Integer.parseInt(pizzaquantity.getText().toString());
                items.append("Pizza x").append(qty).append("\n");
                totalBill += qty * 12.99;
            }

            if (burgercheckbox.isChecked()) {
                int qty = Integer.parseInt(burgerquantity.getText().toString());
                items.append("Burger x").append(qty).append("\n");
                totalBill += qty * 8.99;
            }

            if (friescheckbox.isChecked()) {
                int qty = Integer.parseInt(friesquantity.getText().toString());
                items.append("Fries x").append(qty).append("\n");
                totalBill += qty * 4.99;
            }

            if (sandwichcheckbox.isChecked()) {
                int qty = Integer.parseInt(sandwichquantity.getText().toString());
                items.append("Sandwich x").append(qty).append("\n");
                totalBill += qty * 7.99;
            }

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);



            intent.putExtra("NAME", n);
            intent.putExtra("ORDERTYPE", orderType);
            intent.putExtra("ADDRESS", address);
            intent.putExtra("PAYMENT", paymentMethod);
            intent.putExtra("TOTALBILL", totalBill);


            intent.putExtra("PIZZA_QTY", pizzaQuantity);
            intent.putExtra("BURGER_QTY", burgerQuantity);
            intent.putExtra("FRIES_QTY", friesQuantity);
            intent.putExtra("SANDWICH_QTY", sandwichQuantity);

            startActivity(intent);









        });





        radiobuttons1.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.pickup) {
                deliveryaddress.setText("N/A");
                deliveryaddress.setEnabled(false);
            } else if (checkedId == R.id.delivery) {
                deliveryaddress.setText("");
                deliveryaddress.setEnabled(true);
            }
        });



        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Cancel Order")
                        .setMessage("Are you sure?")
                        .setPositiveButton("Yes",(dialog,which)-> {
                            pizzaquantity.setText("0");
                            burgerquantity.setText("0");
                            friesquantity.setText("0");
                            sandwichquantity.setText("0");
                            radiobuttons1.clearCheck();
                            radiobuttons2.clearCheck();
                            pizzacheckbox.setChecked(false);
                            burgercheckbox.setChecked(false);
                            friescheckbox.setChecked(false);
                            sandwichcheckbox.setChecked(false);
                            name.setText("");
                            deliveryaddress.setText("");

                        })

                        .setNegativeButton("No", (dialog, which) -> dialog.dismiss())
                        .show();

            }
        });



        pluspizza.setOnClickListener(v -> {
            if (pizzacheckbox.isChecked()) {
                int p = Integer.parseInt(pizzaquantity.getText().toString());
                pizzaquantity.setText(String.valueOf(p + 1));
                updateMinusPizza();
            }
        });

        minuspizza.setOnClickListener(v -> {
            if (pizzacheckbox.isChecked()) {
                int p = Integer.parseInt(pizzaquantity.getText().toString());
                if (p > 0) pizzaquantity.setText(String.valueOf(p - 1));
                updateMinusPizza();
            }
        });


        plusburger.setOnClickListener(v -> {
            if (burgercheckbox.isChecked()) {
                int p = Integer.parseInt(burgerquantity.getText().toString());
                burgerquantity.setText(String.valueOf(p + 1));
                updateMinusBurger();
            }
        });

        minusburger.setOnClickListener(v -> {
            if (burgercheckbox.isChecked()) {
                int p = Integer.parseInt(burgerquantity.getText().toString());
                if (p > 0) burgerquantity.setText(String.valueOf(p - 1));
                updateMinusBurger();
            }
        });


        plusfries.setOnClickListener(v -> {
            if (friescheckbox.isChecked()) {
                int p = Integer.parseInt(friesquantity.getText().toString());
                friesquantity.setText(String.valueOf(p + 1));
                updateMinusFries();
            }
        });

        minusfries.setOnClickListener(v -> {
            if (friescheckbox.isChecked()) {
                int p = Integer.parseInt(friesquantity.getText().toString());
                if (p > 0) friesquantity.setText(String.valueOf(p - 1));
                updateMinusFries();
            }
        });


        plussandwich.setOnClickListener(v -> {
            if (sandwichcheckbox.isChecked()) {
                int p = Integer.parseInt(sandwichquantity.getText().toString());
                sandwichquantity.setText(String.valueOf(p + 1));
                updateMinusSandwich();
            }
        });

        minussandwich.setOnClickListener(v -> {
            if (sandwichcheckbox.isChecked()) {
                int p = Integer.parseInt(sandwichquantity.getText().toString());
                if (p > 0) sandwichquantity.setText(String.valueOf(p - 1));
                updateMinusSandwich();
            }
        });
    }


    private int getQuantity(EditText editText) {
        String text = editText.getText().toString();
        if (text.isEmpty()) return 0;
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void updateMinusPizza() {
        minuspizza.setEnabled(getQuantity(pizzaquantity) > 0);
    }

    private void updateMinusBurger() {
        minusburger.setEnabled(getQuantity(burgerquantity) > 0);
    }

    private void updateMinusFries() {
        minusfries.setEnabled(getQuantity(friesquantity) > 0);
    }

    private void updateMinusSandwich() {
        minussandwich.setEnabled(getQuantity(sandwichquantity) > 0);
    }




}
