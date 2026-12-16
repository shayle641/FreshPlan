package com.example.myapplication;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import java.util.Calendar;

public class HomeFragment extends Fragment {
    @Override public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle state) {
        View v=inflater.inflate(R.layout.fragment_home,container,false);
        MainActivity a=(MainActivity)requireActivity();
        LinearLayout list=v.findViewById(R.id.fp_home_list);
        int n=0;
        for(MainActivity.Product p:a.products) if(FreshUi.expiring(p)) {
            n++; FreshUi.line(a,FreshUi.card(a,list),p.name+"  •  תפוגה: "+p.expiry,16,true);
        }
        if(n==0) FreshUi.line(a,FreshUi.card(a,list),"אין מוצרים הקרובים לתפוגה",15,false);
        ((TextView)v.findViewById(R.id.fp_home_count)).setText(a.products.size()+" מוצרים במלאי");
        ((TextView)v.findViewById(R.id.fp_home_expiring)).setText(n+" מוצרים קרובים לתפוגה");
        Calendar c=FreshUi.today(); int index=c.get(Calendar.DAY_OF_WEEK)-1; c.add(Calendar.DAY_OF_YEAR,-index);
        String[] plan=a.plans.get(c.getTimeInMillis());
        if(plan!=null) ((TextView)v.findViewById(R.id.fp_home_meal)).setText(plan[index]);
        v.findViewById(R.id.fp_home_go_inventory).setOnClickListener(x->a.open(1));
        v.findViewById(R.id.fp_home_go_meals).setOnClickListener(x->a.open(2));
        return v;
    }
}