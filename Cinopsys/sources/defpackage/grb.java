package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class grb {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(frb.q, 0);
        map.put(frb.t, 1);
        map.put(frb.u, 2);
        for (frb frbVar : map.keySet()) {
            a.append(((Integer) b.get(frbVar)).intValue(), frbVar);
        }
    }

    public static int a(frb frbVar) {
        Integer num = (Integer) b.get(frbVar);
        if (num != null) {
            return num.intValue();
        }
        w46.u("PriorityMapping is missing known Priority value ", frbVar);
        return 0;
    }

    public static frb b(int i) {
        frb frbVar = (frb) a.get(i);
        if (frbVar != null) {
            return frbVar;
        }
        ds.i(bjb.C(i, "Unknown Priority for value "));
        return null;
    }
}
