package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class ya8 {
    public final tgd a;
    public final ts0 b = new ts0((byte) 15);
    public final ts0 c = new ts0((byte) 16);
    public final jk2 d = new jk2(2);

    public ya8(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object a(String str, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new pu4(str, null, (byte) 21), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object b(ja3 ja3Var) {
        return leg.M0(ja3Var, new va8(null, (byte) 1), this.a, true, false);
    }

    public final Object c(String str, la3 la3Var) {
        return leg.M0(la3Var, new pu4(str, null, (byte) 22), this.a, true, false);
    }

    public final Object d(String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new pu4(str, null, (byte) 23), this.a, true, false);
    }

    public final Object e(String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new pu4(str, null, (byte) 24), this.a, true, false);
    }

    public final Object f(za8 za8Var, ja3 ja3Var) {
        return leg.M0(ja3Var, new wa8(this, za8Var, null, (byte) 0), this.a, false, true);
    }

    public final Object g(la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new va8(null, (byte) 2), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object h(String str, String str2, String str3, String str4, String str5, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new ju6((Object) str2, (Object) str3, (Serializable) str4, (Object) str5, (Serializable) str, (ja3) null, (byte) 2), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object i(za8 za8Var, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new wa8(this, za8Var, null, (byte) 2), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object j(int i, ja3 ja3Var, String str, String str2) {
        Object objM0 = leg.M0(ja3Var, new b7(i, str2, str, (ja3) null, (byte) 27), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
