package com.escowin.app;
import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.*;
import android.widget.*;
import android.graphics.Color;
public class OverlayService extends Service {
  WindowManager wm; View panel;
  public IBinder onBind(Intent i){ return null; }
  public void onCreate(){
    super.onCreate(); wm=(WindowManager)getSystemService(WINDOW_SERVICE);
    LinearLayout box=new LinearLayout(this); box.setOrientation(1); box.setPadding(18,14,18,14); box.setBackgroundColor(Color.rgb(35,18,65));
    TextView title=new TextView(this); title.setText("ESCO WIN   ×"); title.setTextColor(Color.WHITE); title.setTextSize(18); box.addView(title);
    addToggle(box,"BlackJack Win");
    addToggle(box,"Dice 🎲 Win");
    Button launch=new Button(this); launch.setText("ЗАПУСК"); launch.setOnClickListener(v->Toast.makeText(this,"Визуалды мәзір іске қосылды",Toast.LENGTH_SHORT).show()); box.addView(launch);
    panel=box;
    int type=android.os.Build.VERSION.SDK_INT>=26?WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY:WindowManager.LayoutParams.TYPE_PHONE;
    WindowManager.LayoutParams p=new WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.WRAP_CONTENT,type,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);
    p.gravity=Gravity.TOP|Gravity.END; p.x=20; p.y=140;
    wm.addView(panel,p);
    title.setOnClickListener(v->stopSelf());
  }
  void addToggle(LinearLayout box,String label){
    Switch s=new Switch(this); s.setText(label); s.setTextColor(Color.WHITE); s.setChecked(false);
    s.setOnCheckedChangeListener((b,on)->Toast.makeText(this,label+(on?" ON":" OFF"),Toast.LENGTH_SHORT).show()); box.addView(s);
  }
  public void onDestroy(){ if(wm!=null && panel!=null) try{wm.removeView(panel);}catch(Exception e){} super.onDestroy(); }
}
