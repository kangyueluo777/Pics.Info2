package org.opencv.samples.PicsInfo;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends Activity {

    private Button btnAR , btnGps, btnAbout ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAR = (Button) findViewById(R.id.btn_ar);
        btnGps = (Button) findViewById(R.id.btn_GPS);
        btnAbout = (Button) findViewById(R.id.btn_GPS);

        btnAR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it2ar = new Intent(MainActivity.this,ARActivity.class);
                btnAR.setBackgroundColor(Color.DKGRAY);
                startActivity(it2ar);
            }
        });

        btnGps = (Button) findViewById(R.id.btn_GPS);
        btnGps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnGps.setBackgroundColor(Color.DKGRAY);
            }
        });

        btnAbout = (Button) findViewById(R.id.btn_about);
        btnAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnAbout.setBackgroundColor(Color.DKGRAY);
                Intent it2abort = new Intent(MainActivity.this,AboutActivity.class);
                startActivity(it2abort);
            }
        });
    }
}
