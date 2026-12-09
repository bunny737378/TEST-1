package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g9 {
    public static final int a;
    public static final int b;

    static {
        ws4 ws4Var = s6.P;
        a = ws4Var.b();
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        int size = 0;
        while (g2VarE.hasNext()) {
            size += ((s6) g2VarE.next()).q.size();
        }
        b = size;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    public static final qb1 a(s6 s6Var, int i) {
        z8h z8hVar;
        z8h z8hVar2;
        boolean z;
        boolean z2;
        Integer numValueOf;
        s6Var.getClass();
        List list = s6Var.q;
        int iO0 = dbg.o0(s6Var, i);
        z8h z8hVar3 = z8h.u;
        if (iO0 <= 0) {
            if (s6Var.v) {
                z8hVar2 = z8hVar3;
            } else {
                z8hVar = z8h.t;
            }
            z = false;
            if (z8hVar2 != z8hVar3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && iO0 < list.size()) {
                z = true;
            }
            if (z2) {
                numValueOf = Integer.valueOf(i);
            } else {
                numValueOf = null;
            }
            return new qb1(s6Var, iO0, z8hVar2, numValueOf, z ? (Integer) list.get(iO0) : null);
        }
        z8hVar = z8h.q;
        z8hVar2 = z8hVar;
        z = false;
        if (z8hVar2 != z8hVar3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            z = true;
        }
        if (z2) {
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        return new qb1(s6Var, iO0, z8hVar2, numValueOf, z ? (Integer) list.get(iO0) : null);
    }

    public static final ArrayList b(Map map) {
        ws4 ws4Var = s6.P;
        ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            s6 s6Var = (s6) g2Var.next();
            Integer num = (Integer) map.get(s6Var);
            arrayList.add(a(s6Var, num != null ? num.intValue() : 0));
        }
        return arrayList;
    }
}
