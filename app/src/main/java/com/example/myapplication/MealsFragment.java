package com.example.myapplication;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class MealsFragment extends Fragment {
    private Calendar week; private MainActivity a; private LinearLayout list; private TextView heading;
    private static final String[] DAYS={"ראשון","שני","שלישי","רביעי","חמישי","שישי","שבת"};
    @Override public View onCreateView(LayoutInflater inflater,ViewGroup parent,Bundle state){
        View v=inflater.inflate(R.layout.fragment_meals,parent,false);a=(MainActivity)requireActivity(); list=v.findViewById(R.id.fp_meal_list);heading=v.findViewById(R.id.fp_week);
        week=FreshUi.today();week.add(Calendar.DAY_OF_YEAR,1-week.get(Calendar.DAY_OF_WEEK));
        v.findViewById(R.id.fp_prev).setOnClickListener(x->{week.add(Calendar.DAY_OF_YEAR,-7);render();});v.findViewById(R.id.fp_next).setOnClickListener(x->{week.add(Calendar.DAY_OF_YEAR,7);render();});
        v.findViewById(R.id.fp_generate).setOnClickListener(x->{a.plans.put(week.getTimeInMillis(),new String[]{"סלט ירקות","חביתה וירקות","פסטה עגבניות","אורז וירקות","מרק ירקות","טוסט גבינה","סלט פירות"});render();});render();return v;
    }
    private void render(){
        list.removeAllViews();Calendar end=(Calendar)week.clone();end.add(Calendar.DAY_OF_YEAR,6);SimpleDateFormat fmt=new SimpleDateFormat("dd/MM",Locale.ROOT);
        heading.setText(fmt.format(week.getTime())+" – "+fmt.format(end.getTime()));String[] plan=a.plans.get(week.getTimeInMillis());Calendar day=(Calendar)week.clone();
        for(int i=0;i<7;i++){LinearLayout c=FreshUi.card(a,list);FreshUi.line(a,c,"יום "+DAYS[i]+"  •  "+fmt.format(day.getTime()),14,true);FreshUi.line(a,c,plan==null?"טרם תוכננה ארוחה":plan[i],18,false);day.add(Calendar.DAY_OF_YEAR,1);}
    }
}