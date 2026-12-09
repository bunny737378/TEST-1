package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class h8l extends yrk {
    public final w1 t;

    public h8l(w1 w1Var) {
        this.t = w1Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.yrk, defpackage.dsk
    public final dsk o(String str, gi giVar, ArrayList arrayList) {
        int iHashCode = str.hashCode();
        w1 w1Var = this.t;
        switch (iHashCode) {
            case 21624207:
                if (str.equals("getEventName")) {
                    u1l.a(0, "getEventName", arrayList);
                    return new lsk(((jkk) w1Var.u).a);
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    u1l.a(0, "getTimestamp", arrayList);
                    return new cpk(Double.valueOf(((jkk) w1Var.u).b));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    u1l.a(1, "getParamValue", arrayList);
                    String strF = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).f();
                    HashMap map = ((jkk) w1Var.u).c;
                    return sqh.Q(map.containsKey(strF) ? map.get(strF) : null);
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    u1l.a(0, "getParams", arrayList);
                    HashMap map2 = ((jkk) w1Var.u).c;
                    yrk yrkVar = new yrk();
                    for (String str2 : map2.keySet()) {
                        yrkVar.k(str2, sqh.Q(map2.get(str2)));
                    }
                    return yrkVar;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    u1l.a(2, "setParamValue", arrayList);
                    String strF2 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).f();
                    dsk dskVarC = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
                    jkk jkkVar = (jkk) w1Var.u;
                    Object objI = u1l.i(dskVarC);
                    HashMap map3 = jkkVar.c;
                    if (objI == null) {
                        map3.remove(strF2);
                        return dskVarC;
                    }
                    map3.put(strF2, jkk.b(map3.get(strF2), objI, strF2));
                    return dskVarC;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    u1l.a(1, "setEventName", arrayList);
                    dsk dskVarC2 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                    if (dsk.i.equals(dskVarC2) || dsk.j.equals(dskVarC2)) {
                        ds.i("Illegal event name");
                        return null;
                    }
                    ((jkk) w1Var.u).a = dskVarC2.f();
                    return new lsk(dskVarC2.f());
                }
                break;
        }
        return super.o(str, giVar, arrayList);
    }
}
