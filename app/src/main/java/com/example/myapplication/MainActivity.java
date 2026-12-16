package com.example.myapplication;
import android.os.Bundle;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    final ArrayList<Product> products = new ArrayList<>();
    final HashMap<Long, String[]> plans = new HashMap<>();
    int selected = 0;
    static final int[] NAV = {R.id.fp_nav_home, R.id.fp_nav_inventory, R.id.fp_nav_meals, R.id.fp_nav_ai};
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        View root = findViewById(R.id.fp_root);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars() | androidx.core.view.WindowInsetsCompat.Type.ime());
            v.setPadding(bars.left,bars.top,bars.right,bars.bottom); return insets;
        });
        androidx.core.view.ViewCompat.requestApplyInsets(root);
        products.add(new Product("חלב", "מוצרי חלב", "1", sampleDate(1)));
        products.add(new Product("ביצים", "אחר", "6", sampleDate(5)));
        products.add(new Product("עגבניות", "ירקות", "4", sampleDate(2)));
        products.add(new Product("תפוחים", "פירות", "3", sampleDate(6)));
        for (int i = 0; i < NAV.length; i++) {
            final int tab = i;
            findViewById(NAV[i]).setOnClickListener(v -> open(tab));
        }
        open(state == null ? 0 : state.getInt("fp_tab", 0));
    }
    @Override protected void onSaveInstanceState(Bundle out) {
        out.putInt("fp_tab", selected);
        super.onSaveInstanceState(out);
    }
    void open(int tab) {
        selected = tab;
        Fragment f;
        switch(tab) {
            case 1: f = new InventoryFragment(); break;
            case 2: f = new MealsFragment(); break;
            case 3: f = new AiFragment(); break;
            default: f = new HomeFragment();
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.fp_content, f).commit();
        for (int i = 0; i < NAV.length; i++) {
            android.widget.Button b = findViewById(NAV[i]);
            b.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(i == tab ? "#DDF0E3" : "#FFFFFF")));
            b.setTextColor(Color.parseColor(i == tab ? "#17653E" : "#416252"));
        }
    }
    private String sampleDate(int days) {
        Calendar c = Calendar.getInstance(); c.add(Calendar.DAY_OF_YEAR, days);
        return FreshUi.dateFormat().format(c.getTime());
    }
    static class Product {
        String name, category, quantity, expiry;
        Product(String n, String c, String q, String e) {name=n; category=c; quantity=q; expiry=e;}
    }
}