package com.example.myapplication;
import android.app.AlertDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import java.util.Locale;

public class InventoryFragment extends Fragment {
    private static final String[] CATEGORIES={"הכול","מוצרי חלב","ירקות","פירות","אחר"};
    private LinearLayout list; private EditText search; private Spinner filter;
    private MainActivity a;
    @Override public View onCreateView(LayoutInflater inflater, ViewGroup parent, Bundle state) {
        View v=inflater.inflate(R.layout.fragment_inventory,parent,false); a=(MainActivity)requireActivity();
        list=v.findViewById(R.id.fp_product_list); search=v.findViewById(R.id.fp_search); filter=v.findViewById(R.id.fp_category);
        filter.setAdapter(new ArrayAdapter<>(a,android.R.layout.simple_spinner_dropdown_item,CATEGORIES));
        filter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener(){
            public void onItemSelected(AdapterView<?> p,View x,int i,long id){render();}
            public void onNothingSelected(AdapterView<?> p){}
        });
        search.addTextChangedListener(new TextWatcher(){ public void beforeTextChanged(CharSequence s,int st,int c,int af){} public void onTextChanged(CharSequence s,int st,int before,int count){render();} public void afterTextChanged(Editable e){} });
        v.findViewById(R.id.fp_add_product).setOnClickListener(x->edit(null)); render(); return v;
    }
    private void render(){
        list.removeAllViews(); String q=search.getText().toString().trim().toLowerCase(Locale.ROOT); int cat=filter.getSelectedItemPosition();
        for(MainActivity.Product p:a.products){
            if(!p.name.toLowerCase(Locale.ROOT).contains(q) || (cat>0 && !p.category.equals(CATEGORIES[cat]))) continue;
            LinearLayout row=FreshUi.card(a,list); FreshUi.line(a,row,p.name,20,true);
            FreshUi.line(a,row,p.category+"  •  כמות: "+p.quantity+"  •  תפוגה: "+p.expiry,14,false);
            if(FreshUi.expiring(p)) FreshUi.line(a,row,"כדאי לבדוק את תאריך התפוגה",13,true);
            LinearLayout actions=new LinearLayout(a); actions.setOrientation(LinearLayout.HORIZONTAL); row.addView(actions);
            FreshUi.action(a,actions,"עריכה").setOnClickListener(v->edit(p));
            FreshUi.action(a,actions,"מחיקה").setOnClickListener(v->new AlertDialog.Builder(a).setTitle("למחוק את המוצר?").setNegativeButton("ביטול",null).setPositiveButton("מחיקה",(d,w)->{a.products.remove(p);render();}).show());
        }
        if(list.getChildCount()==0) FreshUi.line(a,FreshUi.card(a,list),"אין מוצרים מתאימים",16,false);
    }
    private EditText field(LinearLayout layout,String hint,String value){ EditText e=new EditText(a);e.setHint(hint);e.setText(value);e.setSingleLine(true);layout.addView(e);return e; }
    private void edit(MainActivity.Product p){
        LinearLayout fields=new LinearLayout(a); fields.setOrientation(LinearLayout.VERTICAL); fields.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); int pad=FreshUi.dp(a,18);fields.setPadding(pad,pad,pad,0);
        EditText name=field(fields,"שם המוצר",p==null?"":p.name);
        EditText quantity=field(fields,"כמות",p==null?"1":p.quantity);quantity.setInputType(android.text.InputType.TYPE_CLASS_NUMBER|android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        EditText expiry=field(fields,"תאריך תפוגה DD/MM/YYYY",p==null?"":p.expiry);
        Spinner cat=new Spinner(a);String[] options={"מוצרי חלב","ירקות","פירות","אחר"};cat.setAdapter(new ArrayAdapter<>(a,android.R.layout.simple_spinner_dropdown_item,options));fields.addView(cat);
        if(p!=null) for(int i=0;i<options.length;i++) if(options[i].equals(p.category))cat.setSelection(i);
        AlertDialog d=new AlertDialog.Builder(a).setTitle(p==null?"הוספת מוצר":"עריכת מוצר").setView(fields).setNegativeButton("ביטול",null).setPositiveButton("שמירה",null).create();
        d.setOnShowListener(x->d.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v->{
            String n=name.getText().toString().trim(),q=quantity.getText().toString().trim(),e=expiry.getText().toString().trim();
            if(n.isEmpty()){name.setError("יש להזין שם");return;}
            try{double amount=Double.parseDouble(q);if(amount<=0||Double.isNaN(amount)||Double.isInfinite(amount))throw new Exception();}catch(Exception ex){quantity.setError("יש להזין כמות חיובית");return;}
            try{if(!e.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}")||!FreshUi.dateFormat().format(FreshUi.dateFormat().parse(e)).equals(e))throw new Exception();}catch(Exception ex){expiry.setError("יש להזין תאריך תקין");return;}
            String c=cat.getSelectedItem().toString();if(p==null)a.products.add(new MainActivity.Product(n,c,q,e));else{p.name=n;p.category=c;p.quantity=q;p.expiry=e;}d.dismiss();render();
        }));d.show();
    }
}