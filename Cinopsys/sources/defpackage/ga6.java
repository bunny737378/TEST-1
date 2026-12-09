package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ga6 {
    public static final xt1 d;
    public static final xt1 e;
    public static final xt1 f;
    public static final xt1 g;
    public static final xt1 h;
    public static final xt1 i;
    public final xt1 a;
    public final xt1 b;
    public final int c;

    static {
        xt1 xt1Var = xt1.v;
        d = pp6.m(":");
        e = pp6.m(":status");
        f = pp6.m(":method");
        g = pp6.m(":path");
        h = pp6.m(":scheme");
        i = pp6.m(":authority");
    }

    public ga6(xt1 xt1Var, xt1 xt1Var2) {
        xt1Var.getClass();
        xt1Var2.getClass();
        this.a = xt1Var;
        this.b = xt1Var2;
        this.c = xt1Var2.d() + xt1Var.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ga6)) {
            return false;
        }
        ga6 ga6Var = (ga6) obj;
        return e77.i(this.a, ga6Var.a) && e77.i(this.b, ga6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.s() + ": " + this.b.s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ga6(String str, String str2) {
        this(pp6.m(str), pp6.m(str2));
        xt1 xt1Var = xt1.v;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ga6(xt1 xt1Var, String str) {
        this(xt1Var, pp6.m(str));
        xt1Var.getClass();
        str.getClass();
        xt1 xt1Var2 = xt1.v;
    }
}
