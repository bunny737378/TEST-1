package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class mlk {
    public static final klk d = new klk();
    public static final llk e = new llk(0);
    public final HashMap a;
    public final HashMap b;
    public llk c;

    public mlk(mlk mlkVar) {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        map.putAll(mlkVar.a);
        map2.putAll(mlkVar.b);
        this.c = mlkVar.c;
    }

    public final void a(rkk rkkVar, Object obj, hlk hlkVar) {
        klk klkVar = (klk) this.a.get(rkkVar);
        if (klkVar == null) {
            if (!rkkVar.d || ((zmk) zmk.t.get()).q <= 20) {
                rkkVar.b(obj, hlkVar);
                return;
            } else {
                hlkVar.a(rkkVar.a, obj);
                return;
            }
        }
        switch (klkVar.a) {
            case 0:
                break;
            default:
                if (rkkVar.d && ((zmk) zmk.t.get()).q > 20) {
                    hlkVar.a(rkkVar.a, obj);
                } else {
                    rkkVar.b(obj, hlkVar);
                }
                break;
        }
    }

    public final void b(rkk rkkVar, Iterator it, hlk hlkVar) {
        llk llkVar = (llk) this.b.get(rkkVar);
        if (llkVar != null) {
            llkVar.a(rkkVar, it, hlkVar);
            return;
        }
        llk llkVar2 = this.c;
        if (llkVar2 != null && !this.a.containsKey(rkkVar)) {
            llkVar2.a(rkkVar, it, hlkVar);
        } else {
            while (it.hasNext()) {
                a(rkkVar, it.next(), hlkVar);
            }
        }
    }

    public /* synthetic */ mlk() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = null;
    }
}
