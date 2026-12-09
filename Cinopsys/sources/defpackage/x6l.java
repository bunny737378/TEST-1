package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class x6l extends upk {
    public final /* synthetic */ byte u = 4;
    public final Object v;

    public x6l(z8a z8aVar) {
        super("internal.logger");
        this.v = z8aVar;
        this.t.put("log", new bel(this, false, true));
        this.t.put("silent", new hal("silent", (byte) 1));
        ((upk) this.t.get("silent")).k("log", new bel(this, true, true));
        this.t.put("unmonitored", new hal("unmonitored", (byte) 2));
        ((upk) this.t.get("unmonitored")).k("log", new bel(this, false, false));
    }

    @Override // defpackage.upk
    public final dsk a(gi giVar, List list) {
        TreeMap treeMap;
        byte b = this.u;
        String str = this.q;
        osk oskVar = dsk.i;
        Object obj = this.v;
        String str2 = null;
        switch (b) {
            case 0:
                u1l.a(3, str, list);
                String strF = ((fjk) giVar.b).c(giVar, (dsk) list.get(0)).f();
                dsk dskVar = (dsk) list.get(1);
                fjk fjkVar = (fjk) giVar.b;
                long jH = (long) u1l.h(fjkVar.c(giVar, dskVar).e().doubleValue());
                dsk dskVarC = fjkVar.c(giVar, (dsk) list.get(2));
                HashMap mapJ = dskVarC instanceof yrk ? u1l.j((yrk) dskVarC) : new HashMap();
                w1 w1Var = (w1) obj;
                w1Var.getClass();
                HashMap map = new HashMap();
                for (String str3 : mapJ.keySet()) {
                    HashMap map2 = ((jkk) w1Var.t).c;
                    map.put(str3, jkk.b(map2.containsKey(str3) ? map2.get(str3) : null, mapJ.get(str3), str3));
                }
                ((ArrayList) w1Var.v).add(new jkk(strF, jH, map));
                return oskVar;
            case 1:
                u1l.a(2, "getValue", list);
                dsk dskVarC2 = ((fjk) giVar.b).c(giVar, (dsk) list.get(0));
                dsk dskVarC3 = ((fjk) giVar.b).c(giVar, (dsk) list.get(1));
                String strF2 = dskVarC2.f();
                iik iikVar = (iik) obj;
                Map map3 = (Map) ((c4l) iikVar.t).v.get((String) iikVar.q);
                if (map3 != null && map3.containsKey(strF2)) {
                    str2 = (String) map3.get(strF2);
                }
                return str2 != null ? new lsk(str2) : dskVarC3;
            case 2:
                return oskVar;
            case 3:
                try {
                    return sqh.Q(((w3l) obj).call());
                } catch (Exception unused) {
                    return oskVar;
                }
            default:
                u1l.a(3, str, list);
                ((fjk) giVar.b).c(giVar, (dsk) list.get(0)).f();
                dsk dskVar2 = (dsk) list.get(1);
                fjk fjkVar2 = (fjk) giVar.b;
                dsk dskVarC4 = fjkVar2.c(giVar, dskVar2);
                if (dskVarC4 instanceof csk) {
                    dsk dskVarC5 = fjkVar2.c(giVar, (dsk) list.get(2));
                    if (dskVarC5 instanceof yrk) {
                        yrk yrkVar = (yrk) dskVarC5;
                        HashMap map4 = yrkVar.q;
                        if (map4.containsKey("type")) {
                            String strF3 = yrkVar.i("type").f();
                            int iG = map4.containsKey("priority") ? u1l.g(yrkVar.i("priority").e().doubleValue()) : 1000;
                            fjk fjkVar3 = (fjk) obj;
                            csk cskVar = (csk) dskVarC4;
                            fjkVar3.getClass();
                            if ("create".equals(strF3)) {
                                treeMap = (TreeMap) fjkVar3.t;
                            } else if ("edit".equals(strF3)) {
                                treeMap = (TreeMap) fjkVar3.q;
                            } else {
                                ds.r("Unknown callback type: ".concat(String.valueOf(strF3)));
                            }
                            if (treeMap.containsKey(Integer.valueOf(iG))) {
                                iG = ((Integer) treeMap.lastKey()).intValue() + 1;
                            }
                            treeMap.put(Integer.valueOf(iG), cskVar);
                            return oskVar;
                        }
                        ds.i("Undefined rule type");
                    } else {
                        ds.i("Invalid callback params");
                    }
                } else {
                    ds.i("Invalid callback type");
                }
                return null;
        }
    }

    public x6l(w1 w1Var) {
        super("internal.eventLogger");
        this.v = w1Var;
    }

    public x6l(fjk fjkVar) {
        super("internal.registerCallback");
        this.v = fjkVar;
    }

    public x6l(w3l w3lVar) {
        super("internal.appMetadata");
        this.v = w3lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6l(hal halVar, iik iikVar) {
        super("getValue");
        this.v = iikVar;
    }
}
