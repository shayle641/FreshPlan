package com.example.myapplication;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;

public class AiFragment extends Fragment {
    @Override public View onCreateView(LayoutInflater inflater,ViewGroup parent,Bundle state){
        View v=inflater.inflate(R.layout.fragment_ai,parent,false);MainActivity a=(MainActivity)requireActivity();EditText question=v.findViewById(R.id.fp_question);LinearLayout chat=v.findViewById(R.id.fp_chat);
        v.findViewById(R.id.fp_send).setOnClickListener(x->{String s=question.getText().toString().trim();if(s.isEmpty()){question.setError("יש להזין שאלה");return;}FreshUi.line(a,FreshUi.card(a,chat),"אתה: "+s,16,true);FreshUi.line(a,FreshUi.card(a,chat),"עוזר: חיבור לשירות AI יתווסף בהמשך.",16,false);question.setText("");});
        v.findViewById(R.id.fp_mic).setOnClickListener(x->Toast.makeText(a,"הכתבה קולית תתווסף בהמשך",Toast.LENGTH_SHORT).show());return v;
    }
}