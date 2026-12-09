package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p57 {
    public static final qpb f = new qpb("stremio_button_enabled");
    public static final qpb g = new qpb("nuvio_button_enabled");
    public static final qpb h = new qpb("plex_button_enabled");
    public static final qpb i = new qpb("quick_rate_enabled");
    public final eo3 a;
    public final oyc b;
    public final oyc c;
    public final oyc d;
    public final oyc e;

    public p57(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        ba1 ba1Var = new ba1(eo3Var.b(), (byte) 19);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        rg5 rg5VarK = qgl.K(ba1Var, gx3Var);
        Boolean bool = Boolean.FALSE;
        jy1 jy1Var = nqe.a;
        this.b = rn3.W(rg5VarK, hc3Var, jy1Var, bool);
        this.c = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 20), gx3Var), hc3Var, jy1Var, bool);
        this.d = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 21), gx3Var), hc3Var, jy1Var, bool);
        this.e = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 22), gx3Var), hc3Var, jy1Var, bool);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, la3 la3Var) {
        c57 c57Var;
        if (la3Var instanceof c57) {
            c57Var = (c57) la3Var;
            int i2 = c57Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c57Var.x = i2 - Integer.MIN_VALUE;
            } else {
                c57Var = new c57(this, la3Var);
            }
        } else {
            c57Var = new c57(this, la3Var);
        }
        Object obj = c57Var.v;
        int i3 = c57Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 3);
            c57Var.x = 1;
            Object objE = jn4.E(this.a, ab4Var, c57Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, la3 la3Var) {
        d57 d57Var;
        if (la3Var instanceof d57) {
            d57Var = (d57) la3Var;
            int i2 = d57Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d57Var.x = i2 - Integer.MIN_VALUE;
            } else {
                d57Var = new d57(this, la3Var);
            }
        } else {
            d57Var = new d57(this, la3Var);
        }
        Object obj = d57Var.v;
        int i3 = d57Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 4);
            d57Var.x = 1;
            Object objE = jn4.E(this.a, ab4Var, d57Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(boolean z, la3 la3Var) {
        e57 e57Var;
        if (la3Var instanceof e57) {
            e57Var = (e57) la3Var;
            int i2 = e57Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e57Var.x = i2 - Integer.MIN_VALUE;
            } else {
                e57Var = new e57(this, la3Var);
            }
        } else {
            e57Var = new e57(this, la3Var);
        }
        Object obj = e57Var.v;
        int i3 = e57Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 5);
            e57Var.x = 1;
            Object objE = jn4.E(this.a, ab4Var, e57Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(boolean z, la3 la3Var) {
        f57 f57Var;
        if (la3Var instanceof f57) {
            f57Var = (f57) la3Var;
            int i2 = f57Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f57Var.x = i2 - Integer.MIN_VALUE;
            } else {
                f57Var = new f57(this, la3Var);
            }
        } else {
            f57Var = new f57(this, la3Var);
        }
        Object obj = f57Var.v;
        int i3 = f57Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 6);
            f57Var.x = 1;
            Object objE = jn4.E(this.a, ab4Var, f57Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
