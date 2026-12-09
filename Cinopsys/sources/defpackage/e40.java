package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e40 {
    public static final k3b a;

    static {
        mp4 mp4Var = mp4.q;
        a = new k3b(mp4Var, mp4Var);
    }

    public static final void a(b40 b40Var, List list, uu5 uu5Var, int i) {
        uu5Var.k0(-1794596951);
        int i2 = (i & 6) == 0 ? (uu5Var.g(b40Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 32 : 16;
        }
        byte b = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                a40 a40Var = (a40) list.get(i3);
                vt5 vt5Var = (vt5) a40Var.a;
                int i4 = a40Var.b;
                int i5 = a40Var.c;
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = ou.d;
                    uu5Var.t0(objT);
                }
                wa9 wa9Var = (wa9) objT;
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9Var);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                vt5Var.g(b40Var.subSequence(i4, i5).t, uu5Var, 0);
                uu5Var.r(true);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40(b40Var, list, i, b);
        }
    }

    public static final boolean b(b40 b40Var) {
        int length = b40Var.t.length();
        List list = b40Var.q;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                a40 a40Var = (a40) list.get(i);
                if ((a40Var.a instanceof jcg) && e77.i("androidx.compose.foundation.text.inlineContent", a40Var.d) && c40.b(0, length, a40Var.b, a40Var.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final k3b c(b40 b40Var, Map map) {
        if (map == null || map.isEmpty()) {
            return a;
        }
        List listB = b40Var.b(b40Var.t.length(), "androidx.compose.foundation.text.inlineContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = listB.size();
        for (int i = 0; i < size; i++) {
            a40 a40Var = (a40) listB.get(i);
            Object obj = a40Var.a;
            int i2 = a40Var.c;
            int i3 = a40Var.b;
            w17 w17Var = (w17) map.get(obj);
            if (w17Var != null) {
                arrayList.add(new a40(i3, i2, w17Var.a));
                arrayList2.add(new a40(i3, i2, w17Var.b));
            }
        }
        return new k3b(arrayList, arrayList2);
    }
}
