
package com.tanha.vpn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    int purple = Color.rgb(170, 80, 255);
    int white = Color.WHITE;
    boolean connected = false;
    TextView status, button, countryInfo;

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(10,8,19));
        getWindow().setNavigationBarColor(Color.rgb(10,8,19));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(25,35,25,25);
        root.setBackgroundColor(Color.rgb(10,8,19));

        TextView title = text("TANHA VPN", 30, purple);
        root.addView(title);

        TextView subtitle = text("YOUR CONNECTION, YOUR FREEDOM", 11,
                Color.LTGRAY);
        subtitle.setPadding(0,8,0,35);
        root.addView(subtitle);

        status = text("DISCONNECTED", 15, Color.LTGRAY);
        root.addView(status);

        TextView shield = text("🛡", 75, white);
        GradientDrawable circle = new GradientDrawable();
        circle.setShape(GradientDrawable.OVAL);
        circle.setColor(Color.rgb(29,15,48));
        circle.setStroke(4,purple);

        LinearLayout.LayoutParams shieldParams =
                new LinearLayout.LayoutParams(190,190);
        shieldParams.setMargins(0,25,0,25);
        shield.setBackground(circle);
        root.addView(shield, shieldParams);

        button = text("CONNECT",20,white);
        button.setBackground(shape(purple,35));
        button.setPadding(15,18,15,18);

        root.addView(button,new LinearLayout.LayoutParams(
                -1,-2));

        button.setOnClickListener(v -> {
            connected = !connected;
            status.setText(connected ?
                    "DEMO MODE - NOT CONNECTED" : "DISCONNECTED");
            status.setTextColor(connected ?
                    Color.YELLOW : Color.LTGRAY);
            button.setText(connected ? "DISCONNECT" : "CONNECT");
        });

        TextView serverTitle = text("🌍  SELECT SERVER",15,white);
        serverTitle.setGravity(Gravity.RIGHT);
        serverTitle.setPadding(0,30,0,10);
        root.addView(serverTitle);

        Spinner servers = new Spinner(this);
        String[] countries = {
            "Germany 🇩🇪",
            "Netherlands 🇳🇱",
            "Finland 🇫🇮",
            "United States 🇺🇸"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,countries);
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        servers.setAdapter(adapter);

        root.addView(servers,new LinearLayout.LayoutParams(-1,55));

        countryInfo = text("SERVER: Germany 🇩🇪",14,white);
        countryInfo.setPadding(0,25,0,10);
        root.addView(countryInfo);

        servers.setOnItemSelectedListener(
            new android.widget.AdapterView.OnItemSelectedListener() {
                public void onNothingSelected(
                    android.widget.AdapterView<?> p) {}
                public void onItemSelected(
                    android.widget.AdapterView<?> p,
                    View v,int position,long id) {
                    countryInfo.setText(
                        "SERVER: " + countries[position]);
                }
            }
        );

        TextView footer = text(
            "TANHA VPN  •  VERSION 1.0",11,Color.GRAY);
        footer.setPadding(0,35,0,0);
        root.addView(footer);

        setContentView(root);
    }
}
