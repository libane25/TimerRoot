package com.libane25.dirtyclonecheck;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.FileReader;

public class MainActivity extends Activity {
    private String readKernelVersion() {
        try (BufferedReader reader = new BufferedReader(new FileReader("/proc/version"))) {
            String line = reader.readLine();
            return line == null ? "Unavailable" : line;
        } catch (Exception e) {
            return "Unavailable (" + e.getClass().getSimpleName() + ")";
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        StringBuilder report = new StringBuilder();
        report.append("DIRTYCLONE DEVICE CHECK\n");
        report.append("=======================\n\n");
        report.append("This app only reports public device/build information.\n");
        report.append("It does not run exploits, request root, or modify the device.\n\n");
        report.append("Manufacturer: ").append(Build.MANUFACTURER).append('\n');
        report.append("Model: ").append(Build.MODEL).append('\n');
        report.append("Device: ").append(Build.DEVICE).append('\n');
        report.append("Product: ").append(Build.PRODUCT).append('\n');
        report.append("Android: ").append(Build.VERSION.RELEASE).append('\n');
        report.append("SDK: ").append(Build.VERSION.SDK_INT).append('\n');
        report.append("Security patch: ").append(Build.VERSION.SECURITY_PATCH).append('\n');
        report.append("Supported ABIs: ");
        if (Build.SUPPORTED_ABIS != null) {
            for (int i = 0; i < Build.SUPPORTED_ABIS.length; i++) {
                if (i > 0) report.append(", ");
                report.append(Build.SUPPORTED_ABIS[i]);
            }
        }
        report.append("\n\nKernel:\n").append(readKernelVersion()).append('\n');

        TextView text = new TextView(this);
        text.setText(report.toString());
        text.setTextSize(15);
        text.setTextIsSelectable(true);
        text.setPadding(32, 32, 32, 32);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(text);
        setContentView(scroll);
    }
}
