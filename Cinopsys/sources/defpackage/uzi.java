package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uzi {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        Map mapC0 = jk8.c0(linkedHashMap);
        linkedHashMap.clear();
        Iterator it = mapC0.values().iterator();
        while (it.hasNext()) {
            ((pzi) it.next()).b();
        }
    }

    public final String toString() {
        String strD = r1d.a(uzi.class).d();
        if (strD == null) {
            strD = "ViewModelStore";
        }
        int iHashCode = hashCode();
        jn4.y(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return strD + "@" + string + "(keys=" + ql2.D1(this.a.keySet()) + ")";
    }
}
