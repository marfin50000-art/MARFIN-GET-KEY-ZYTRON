package com.marfin.zytron.activator;

import android.app.Activity;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.Intent;
import org.json.JSONObject;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.OutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MainActivity extends Activity {

    private EditText keyInput;
    private TextView status;

    private final String API =
        "https://marfin-get-key-zytron.vercel.app/api/activate";

    private final String APP_ID = "zytron";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(13, 10, 20));

        TextView title = new TextView(this);
        title.setText("MARFIN ZYTRON");
        title.setTextSize(26);
        title.setTextColor(Color.rgb(170, 100, 255));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        keyInput = new EditText(this);
        keyInput.setSingleLine(true);
        keyInput.setHint("Masukkan License Key");
        keyInput.setTextColor(Color.WHITE);
        keyInput.setHintTextColor(Color.GRAY);
        layout.addView(keyInput);

        Button activate = new Button(this);
        activate.setText("AKTIFKAN KEY");
        layout.addView(activate);

        status = new TextView(this);
        status.setTextColor(Color.WHITE);
        status.setGravity(Gravity.CENTER);
        status.setText("Silakan masukkan key.");
        layout.addView(status);

        setContentView(layout);

        activate.setOnClickListener(v -> activateKey());
    }

    private void activateKey() {
        String key = keyInput.getText().toString().trim();

        if (key.isEmpty()) {
            status.setText("Masukkan key terlebih dahulu.");
            return;
        }

        status.setText("Memeriksa key...");

        new Thread(() -> {
            HttpURLConnection connection = null;

            try {
                String deviceId = Settings.Secure.getString(
                    getContentResolver(),
                    Settings.Secure.ANDROID_ID
                );

                JSONObject data = new JSONObject();
                data.put("key", key);
                data.put("deviceId", deviceId);
                data.put("appId", APP_ID);

                URL url = new URL(API);
                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("POST");
                connection.setConnectTimeout(15000);
                connection.setReadTimeout(15000);
                connection.setDoOutput(true);
                connection.setRequestProperty(
                    "Content-Type", "application/json"
                );

                OutputStream output = connection.getOutputStream();
                output.write(data.toString().getBytes("UTF-8"));
                output.close();

                int code = connection.getResponseCode();

                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                        code >= 200 && code < 300
                        ? connection.getInputStream()
                        : connection.getErrorStream()
                    )
                );

                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                reader.close();

                JSONObject result =
                    new JSONObject(response.toString());

                boolean success = result.optBoolean("ok", false);

                runOnUiThread(() -> {
                    if (success) {
                        status.setText("AKTIVASI BERHASIL");
                        launchZytron();
                    } else {
                        status.setText(
                            result.optString(
                                "message", "Aktivasi gagal."
                            )
                        );
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() ->
                    status.setText("Gagal terhubung ke server.")
                );
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
        }).start();
    }

    private void launchZytron() {
        Intent intent = getPackageManager()
            .getLaunchIntentForPackage("com.zytron.porosh");

        if (intent != null) {
            startActivity(intent);
        } else {
            status.setText("Aplikasi Zytron belum terpasang.");
        }
    }
}
