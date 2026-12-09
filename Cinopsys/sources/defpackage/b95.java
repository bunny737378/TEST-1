package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b95 {
    public static final hb7 a = dtk.b(new fw4((byte) 12));

    public static final boolean a(pb7 pb7Var) {
        wa7 wa7Var = (wa7) pb7Var.get("enabled");
        if (wa7Var == null) {
            return true;
        }
        if (!(wa7Var instanceof zb7)) {
            return false;
        }
        zb7 zb7Var = (zb7) wa7Var;
        return !zb7Var.f() && e77.i(xa7.d(zb7Var), Boolean.TRUE);
    }

    public static final a95 b(String str) {
        ba5 ba5Var;
        hb7 hb7Var = a;
        if (str == null || xcg.X0(str)) {
            return new a95();
        }
        try {
            wa7 wa7VarD = hb7Var.d(str);
            pb7 pb7Var = wa7VarD instanceof pb7 ? (pb7) wa7VarD : null;
            if (pb7Var == null) {
                return new a95();
            }
            boolean zA = a(pb7Var);
            Object obj = pb7Var.get("themes");
            Iterable<wa7> iterable = obj instanceof ja7 ? (ja7) obj : null;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            for (wa7 wa7Var : iterable) {
                if (!(wa7Var instanceof pb7) || a((pb7) wa7Var)) {
                    try {
                        ba5Var = (ba5) hb7Var.a(ba5.Companion.serializer(), wa7Var);
                    } catch (IllegalArgumentException unused) {
                        ba5Var = null;
                    }
                } else {
                    ba5Var = null;
                }
                if (ba5Var != null) {
                    arrayList.add(ba5Var);
                }
            }
            return new a95(arrayList, zA);
        } catch (IllegalArgumentException unused2) {
            return new a95();
        }
    }
}
