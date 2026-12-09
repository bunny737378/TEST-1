package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ldh {
    public static final Map a = jk8.S(new k3b(bz1.t, 110), new k3b(bz1.u, 170));
    public static final Set b = ze0.f1(new hdh[]{hdh.u, hdh.x});

    public static f5h a(edh edhVar) {
        return (d(edhVar) == null || edhVar.g || edhVar.h) ? f5h.u : f5h.q;
    }

    public static ArrayList b(edh edhVar, f5h f5hVar, bz1 bz1Var) {
        ws4 ws4Var = hdh.z;
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            int iOrdinal = ((hdh) next).ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal != 4) {
                    if (iOrdinal != 5 || (edhVar.n != null && edhVar.l != null)) {
                        arrayListU.add(next);
                    }
                } else if (f5hVar == f5h.q && d(edhVar) != null) {
                    arrayListU.add(next);
                }
            } else if (bz1Var == bz1.v || (f5hVar != f5h.u && c(edhVar, f5hVar))) {
                arrayListU.add(next);
            }
        }
        return arrayListU;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0030 A[RETURN] */
    public static boolean c(edh edhVar, f5h f5hVar) {
        String string;
        int iOrdinal = f5hVar.ordinal();
        if (iOrdinal == 0) {
            if (d(edhVar) != null) {
                return true;
            }
            return false;
        }
        if (iOrdinal == 1) {
            String str = edhVar.i;
            if (str == null || (string = xcg.y1(str).toString()) == null || string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                return false;
            }
        } else if (iOrdinal != 2) {
            qp3.c();
            return false;
        }
        return true;
    }

    public static String d(edh edhVar) {
        String string;
        String str = edhVar.f;
        if (str == null || (string = xcg.y1(str).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }
}
