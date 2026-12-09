package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface xyb {
    Object a(String str, xta xtaVar);

    Object b(int i, int i2, la3 la3Var, String str);

    Object c(String str, ja3 ja3Var);

    Object d(String str, tyb tybVar, boolean z, int i, int i2, ja3 ja3Var);

    rg5 e();

    Object f(int i, String str, String str2, int i2, ja3 ja3Var);

    Object g(int i, String str, String str2, int i2, ja3 ja3Var);

    default Object h(int i, int i2, la3 la3Var, String str, String str2, String str3) {
        return new z2b(mp4.q, new b3b(i, i2, 1, 0));
    }

    Object i(la3 la3Var);

    Object j(String str, ja3 ja3Var);

    Object k(int i, int i2, la3 la3Var, String str, String str2);

    default Object l(String str, String str2, String str3, la3 la3Var) {
        return new esa(mp4.q, null);
    }

    Object m(int i, String str, String str2, int i2, ja3 ja3Var);

    Object n(String str, ja3 ja3Var);

    Object o(String str, ja3 ja3Var);

    default Object p(String str, ja3 ja3Var) {
        return new acd(new UnsupportedOperationException("No user search on this backend"));
    }

    default Object q(int i, int i2, ja3 ja3Var, String str) {
        return new z2b(mp4.q, new b3b(i, i2, 1, 0));
    }

    Object r(String str, ja3 ja3Var);

    rg5 s();

    Object t(int i, String str, String str2, int i2, ja3 ja3Var);

    Object u(ja3 ja3Var);
}
