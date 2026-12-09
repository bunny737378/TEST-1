package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public interface frk {
    static dsk l(frk frkVar, lsk lskVar, gi giVar, ArrayList arrayList) {
        String str = lskVar.q;
        if (frkVar.m(str)) {
            dsk dskVarI = frkVar.i(str);
            if (dskVarI instanceof upk) {
                return ((upk) dskVarI).a(giVar, arrayList);
            }
            ds.i(bjb.D(str, " is not a function"));
            return null;
        }
        if ("hasOwnProperty".equals(str)) {
            u1l.a(1, "hasOwnProperty", arrayList);
            return frkVar.m(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).f()) ? dsk.n : dsk.o;
        }
        ds.i(bjb.p("Object has no function ", str));
        return null;
    }

    dsk i(String str);

    void k(String str, dsk dskVar);

    boolean m(String str);
}
