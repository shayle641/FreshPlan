package com.example.myapplication;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

final class FreshUi {
    static int dp(Context c, int v) { return Math.round(v*c.getResources().getDisplayMetrics().density); }
    static SimpleDateFormat dateFormat() {
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy", Locale.ROOT); f.setLenient(false); return f;
    }
    static Calendar today() {
        Calendar c=Calendar.getInstance(); c.set(Calendar.HOUR_OF_DAY,0); c.set(Calendar.MINUTE,0); c.set(Calendar.SECOND,0); c.set(Calendar.MILLISECOND,0); return c;
    }
    static boolean expiring(MainActivity.Product p) {
        try { Calendar limit=today(); limit.add(Calendar.DAY_OF_YEAR,3); return !dateFormat().parse(p.expiry).after(limit.getTime()); }
        catch(Exception e) { return false; }
    }
    static LinearLayout card(Context c, LinearLayout parent) {
        LinearLayout l=new LinearLayout(c); l.setOrientation(LinearLayout.VERTICAL); l.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        l.setBackgroundResource(R.drawable.fp_card); int p=dp(c,14); l.setPadding(p,p,p,p);
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=dp(c,9); parent.addView(l,lp); return l;
    }
    static TextView line(Context c, LinearLayout parent, String s, int size, boolean bold) {
        TextView t=new TextView(c); t.setText(s); t.setTextSize(size); t.setTextColor(Color.parseColor("#193D30"));
        if(bold) t.setTypeface(null,Typeface.BOLD); t.setPadding(0,dp(c,3),0,dp(c,3)); parent.addView(t); return t;
    }
    static Button action(Context c, LinearLayout parent, String s) {
        Button b=new Button(c); b.setText(s); b.setAllCaps(false); b.setTextColor(Color.parseColor("#17653E")); parent.addView(b); return b;
    }
}