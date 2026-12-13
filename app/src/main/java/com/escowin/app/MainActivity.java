package com.escowin.app;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.view.Gravity;
public class MainActivity extends Activity {
  public void onCreate(Bundle b) {
    super.onCreate(b);
    LinearLayout box = new LinearLayout(this);
    box.setOrientation(1); box.setGravity(Gravity.CENTER); box.setPadding(28,28,28,28);
    box.setBackgroundColor(Color.rgb(19,10,38));
    TextView title = new TextView(this); title.setText("ESCO WIN"); title.setTextSize(30); title.setTextColor(Color.WHITE); title.setGravity(Gravity.CENTER);
    TextView info = new TextView(this); info.setText("Визуалды мәзір. Ойын нәтижелеріне әсер етпейді."); info.setTextColor(Color.LTGRAY); info.setGravity(Gravity.CENTER); info.setPadding(0,24,0,24);
    Button grant = new Button(this); grant.setText("ҚАЛҚЫМАЛЫ МӘЗІРГЕ РҰҚСАТ БЕРУ");
    grant.setOnClickListener(v -> {
      if (!Settings.canDrawOverlays(this)) startActivityForResult(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:"+getPackageName())), 10);
      else startService(new Intent(this, OverlayService.class));
    });
    box.addView(title); box.addView(info); box.addView(grant); setContentView(box);
  }
  protected void onActivityResult(int r,int c,Intent d) { super.onActivityResult(r,c,d); if(Settings.canDrawOverlays(this)) startService(new Intent(this,OverlayService.class)); }
}
