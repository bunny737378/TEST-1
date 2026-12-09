package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class pae {
    public static final ef8 e = new ef8("SessionExpiryManager");
    public final zsg a;
    public final hc3 b;
    public final n5g c;
    public final rg5 d;

    public pae(zsg zsgVar, hc3 hc3Var) {
        zsgVar.getClass();
        hc3Var.getClass();
        this.a = zsgVar;
        this.b = hc3Var;
        n5g n5gVarA = o5g.a(Boolean.FALSE);
        this.c = n5gVarA;
        this.d = leg.a0(bv3.p(zsgVar.g, zsgVar.f, n5gVarA, new ni8(4, null, (byte) 1)));
    }

    public final Object a(wv0 wv0Var, la3 la3Var) {
        Objects.toString(wv0Var);
        e.getClass();
        this.c.n(null, Boolean.FALSE);
        Object objJ = this.a.j(wv0Var, la3Var);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objJ != jc3Var) {
            objJ = woiVar;
        }
        return objJ == jc3Var ? objJ : woiVar;
    }

    public final Object b(wv0 wv0Var, la3 la3Var) {
        Objects.toString(wv0Var);
        e.getClass();
        this.c.n(null, Boolean.FALSE);
        Object objJ = this.a.j(wv0Var, la3Var);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objJ != jc3Var) {
            objJ = woiVar;
        }
        return objJ == jc3Var ? objJ : woiVar;
    }
}
