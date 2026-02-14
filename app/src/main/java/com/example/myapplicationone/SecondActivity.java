package com.example.myapplicationone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView displayname, displayordertype, displayaddress, displaypaymentmethod,
            displaypizzaqty, displayburgerqty, displaysandwichqty, displayfriesqty, displaytotalbill;


    Button sharedetails;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        sharedetails=findViewById(R.id.sharedetails);
        displayname = findViewById(R.id.displayname);
        displayordertype = findViewById(R.id.displayordertype);
        displayaddress = findViewById(R.id.displayaddress);
        displaypaymentmethod = findViewById(R.id.displaypaymentmethod);
        displaypizzaqty = findViewById(R.id.displaypizzaqty);
        displayburgerqty = findViewById(R.id.displayburgerqty);
        displaysandwichqty = findViewById(R.id.displaysandwichqty);
        displayfriesqty = findViewById(R.id.displayfriesqty);
        displaytotalbill = findViewById(R.id.displaytotalbill);


        Intent intent = getIntent();
        String name = intent.getStringExtra("NAME");
        String orderType = intent.getStringExtra("ORDERTYPE");
        String address = intent.getStringExtra("ADDRESS");
        String paymentMethod = intent.getStringExtra("PAYMENT");
        double totalBill = intent.getDoubleExtra("TOTALBILL", 0);

        int pizzaQty = intent.getIntExtra("PIZZA_QTY", 0);
        int burgerQty = intent.getIntExtra("BURGER_QTY", 0);
        int friesQty = intent.getIntExtra("FRIES_QTY", 0);
        int sandwichQty = intent.getIntExtra("SANDWICH_QTY", 0);


        displayname.setText(name);
        displayordertype.setText(orderType);
        displayaddress.setText(address);
        displaypaymentmethod.setText(paymentMethod);
        displaytotalbill.setText(String.valueOf(totalBill));

        displaypizzaqty.setText(String.valueOf(pizzaQty));
        displayburgerqty.setText(String.valueOf(burgerQty));
        displaysandwichqty.setText(String.valueOf(sandwichQty));
        displayfriesqty.setText(String.valueOf(friesQty));

        sharedetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                StringBuilder orderDetails = new StringBuilder();
                orderDetails.append("Order Details:\n");
                orderDetails.append("Name: ").append(name).append("\n");
                orderDetails.append("Order Type: ").append(orderType).append("\n");
                orderDetails.append("Address: ").append(address).append("\n");
                orderDetails.append("Payment: ").append(paymentMethod).append("\n\n");

                orderDetails.append("Items:\n");
                if (pizzaQty > 0) orderDetails.append("Pizza x").append(pizzaQty).append("\n");
                if (burgerQty > 0) orderDetails.append("Burger x").append(burgerQty).append("\n");
                if (friesQty > 0) orderDetails.append("Fries x").append(friesQty).append("\n");
                if (sandwichQty > 0) orderDetails.append("Sandwich x").append(sandwichQty).append("\n");

                orderDetails.append("\nTotal Bill: $").append(String.format("%.2f", totalBill));


                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, orderDetails.toString());


                startActivity(Intent.createChooser(shareIntent, "Share your order via"));
            }
        });


    }



}
