package com.novavpn.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private boolean connected = false;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(35, 35, 35, 35);
        layout.setBackgroundColor(Color.rgb(10, 15, 30));

        TextView title = new TextView(this);
        title.setText("NOVA VPN");
        title.setTextSize(32);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("YOUR PRIVACY. YOUR CONTROL.");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("DISCONNECTED");
        status.setTextColor(Color.WHITE);
        status.setTextSize(20);
        status.setGravity(Gravity.CENTER);
        status.setPadding(20, 70, 20, 70);

        Button connect = new Button(this);
        connect.setText("CONNECT");

        connect.setOnClickListener(v -> {
            connected = !connected;
            status.setText(connected
                ? "DEMO MODE - NOT PROTECTED"
                : "DISCONNECTED");
            connect.setText(connected ? "DISCONNECT" : "CONNECT");
        });

        TextView server = new TextView(this);
        server.setText("Server: Demo Server");
        server.setTextColor(Color.WHITE);
        server.setGravity(Gravity.CENTER);
        server.setPadding(20, 50, 20, 20);

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(status);
        layout.addView(connect);
        layout.addView(server);

        setContentView(layout);
    }
}

