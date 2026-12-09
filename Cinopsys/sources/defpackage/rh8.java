package defpackage;

import com.cinopsys.movieshows.MainActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rh8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ LinkedHashMap t;

    public /* synthetic */ rh8(LinkedHashMap linkedHashMap, byte b) {
        this.q = b;
        this.t = linkedHashMap;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        LinkedHashMap linkedHashMap = this.t;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj;
                int i = MainActivity.M0;
                wv0Var.getClass();
                Boolean bool = (Boolean) jk8.R(wv0Var, linkedHashMap);
                bool.getClass();
                return bool;
            case 1:
                mui muiVar = (mui) obj;
                muiVar.getClass();
                Integer num = (Integer) linkedHashMap.get(muiVar.h);
                return Integer.valueOf(num != null ? num.intValue() : 0);
            default:
                iji ijiVar = (iji) obj;
                ijiVar.getClass();
                lv4 lv4Var = (lv4) linkedHashMap.get(new k3b(Integer.valueOf(((Number) ijiVar.q).intValue()), Integer.valueOf(((Number) ijiVar.t).intValue())));
                return Boolean.valueOf((lv4Var != null ? lv4Var.o : null) == null);
        }
    }
}
