package com.example.minimaltext;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(48, 48, 48, 48);

        ImageView image = new ImageView(this);
        image.setImageResource(R.drawable.banner);
        LinearLayout.LayoutParams imgParams = new LinearLayout.LayoutParams(400, 400);
        imgParams.bottomMargin = 32;
        image.setLayoutParams(imgParams);

        TextView tv = new TextView(this);
        tv.setText("Ginger Installer");
        tv.setTextSize(22f);
        tv.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        textParams.bottomMargin = 32;
        tv.setLayoutParams(textParams);

        Button downloadBtn = new Button(this);
        downloadBtn.setText("Install Ginger APK");
        downloadBtn.setOnClickListener(v -> installBundledApk());

        layout.addView(image);
        layout.addView(tv);
        layout.addView(downloadBtn);

        setContentView(layout);
    }

    private void installBundledApk() {
        try {
            File outFile = new File(getCacheDir(), "ginger.apk");
            try (InputStream in = getAssets().open("ginger.apk");
                 FileOutputStream out = new FileOutputStream(outFile)) {
                byte[] buffer = new byte[8192];
                int read;
                while ((read = in.read(buffer)) != -1) {
                    out.write(buffer, 0, read);
                }
            }

            Uri apkUri = FileProvider.getUriForFile(
                    this, "com.example.minimaltext.fileprovider", outFile);
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(apkUri, "application/vnd.android.package-archive");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
