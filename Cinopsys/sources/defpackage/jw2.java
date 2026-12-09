package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.cinopsys.movieshows.CinopsysApp;
import com.cinopsys.movieshows.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jw2 implements moa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw2 b;

    public /* synthetic */ jw2(pw2 pw2Var, byte b) {
        this.a = b;
        this.b = pw2Var;
    }

    @Override // defpackage.moa
    public final void a(pw2 pw2Var) {
        byte b = this.a;
        pw2 pw2Var2 = this.b;
        switch (b) {
            case 0:
                pw2Var.getClass();
                Bundle bundleO = ((pq6) pw2Var2.v.u).o("android:support:activity-result");
                if (bundleO != null) {
                    nw2 nw2Var = pw2Var2.A;
                    LinkedHashMap linkedHashMap = nw2Var.b;
                    LinkedHashMap linkedHashMap2 = nw2Var.a;
                    Bundle bundle = nw2Var.g;
                    ArrayList<Integer> integerArrayList = bundleO.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleO.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = bundleO.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            nw2Var.d.addAll(stringArrayList2);
                        }
                        Bundle bundle2 = bundleO.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        int size = stringArrayList.size();
                        for (int i = 0; i < size; i++) {
                            String str = stringArrayList.get(i);
                            if (linkedHashMap.containsKey(str)) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    bki.g(linkedHashMap2).remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i);
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            String str2 = stringArrayList.get(i);
                            str2.getClass();
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                            nw2Var.b.put(str3, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            case 1:
                kq5 kq5Var = (kq5) ((lq5) pw2Var2).N.q;
                kq5Var.x.b(kq5Var, kq5Var, null);
                break;
            default:
                MainActivity mainActivity = (MainActivity) pw2Var2;
                int i2 = MainActivity.M0;
                pw2Var.getClass();
                Context applicationContext = mainActivity.getApplicationContext();
                applicationContext.getClass();
                ((CinopsysApp) applicationContext).d().d(mainActivity);
                break;
        }
    }
}
