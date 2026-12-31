package com.yingshicang.player;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.res.Configuration;

public class MainActivity extends Activity {
    private int dp(float n) { return (int)(n * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView label(String s, int size) {
        TextView v = new TextView(this); v.setText(s); v.setTextSize(size);
        v.setTextColor(Color.WHITE); v.setGravity(Gravity.CENTER_VERTICAL);
        v.setTypeface(Typeface.DEFAULT, Typeface.BOLD); return v;
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        boolean tv = getPackageName().endsWith(".tv") ||
            (getResources().getConfiguration().uiMode & Configuration.UI_MODE_TYPE_MASK) == Configuration.UI_MODE_TYPE_TELEVISION;
        boolean tablet = getPackageName().endsWith(".tablet") ||
            getResources().getConfiguration().smallestScreenWidthDp >= 600;
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(tv ? 42 : 20), dp(24), dp(tv ? 42 : 20), dp(24));
        root.setBackgroundColor(Color.rgb(15,19,29));
        root.addView(label("尤湖沿影视仓", tv ? 30 : 24), new LinearLayout.LayoutParams(-1, dp(54)));
        TextView sub = label("纯净播放器 · 影视内容由用户自行配置", tv ? 16 : 14);
        sub.setTextColor(Color.LTGRAY); root.addView(sub, new LinearLayout.LayoutParams(-1, dp(42)));
        String[] names = {"首页","点播","直播","搜索","播放记录","设置"};
        int columns = tv ? 4 : (tablet ? 3 : 2);
        LinearLayout row = null;
        for (int i=0; i<names.length; i++) {
            if (row == null) { row = new LinearLayout(this); row.setOrientation(LinearLayout.HORIZONTAL); }
            TextView item = label(names[i], tv ? 22 : 18); item.setGravity(Gravity.CENTER);
            item.setBackgroundColor(Color.rgb(35,45,64)); item.setFocusable(true); item.setClickable(true);
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, dp(tv ? 112 : 88), 1);
            p.setMargins(dp(6),dp(6),dp(6),dp(6)); row.addView(item,p);
            item.setOnFocusChangeListener((v,has)->v.setBackgroundColor(has?Color.rgb(40,105,190):Color.rgb(35,45,64)));
            if ((i+1)%columns==0 || i==names.length-1) {
                root.addView(row,new LinearLayout.LayoutParams(-1,dp(tv?130:104))); row=null;
            }
        }
        TextView note=label("工程启动界面：播放内核及上游功能正在分阶段接入。",14);
        note.setTextColor(Color.LTGRAY); root.addView(note,new LinearLayout.LayoutParams(-1,dp(64)));
        setContentView(root);
    }
}
