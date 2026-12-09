package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zm9 {
    public static final Set a = ze0.f1(new wv0[]{wv0.u, wv0.v});

    public static final boolean a(wv0 wv0Var, String str, String str2) {
        str2.getClass();
        wv0Var.getClass();
        if (str == null) {
            return false;
        }
        List list = kfa.r;
        int iG0 = v7h.g0(wv0Var);
        return str.equals(str2) || (1 <= iG0 && iG0 < str.length() && xcg.x1(iG0, str).equals(str2));
    }

    public static final boolean b(Double d, double d2, wv0 wv0Var) {
        wv0Var.getClass();
        if (d == null || d.doubleValue() != d2) {
            return d != null && a.contains(wv0Var) && Math.floor(d.doubleValue()) == d2;
        }
        return true;
    }
}
