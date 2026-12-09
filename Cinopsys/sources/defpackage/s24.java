package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s24 {
    public static final qpb g = new qpb("detail_section_order_movie");
    public static final qpb h = new qpb("detail_section_order_show");
    public static final qpb i = new qpb("detail_section_hidden_movie");
    public static final qpb j = new qpb("detail_section_hidden_show");
    public final hc3 a;
    public final eo3 b;
    public final oyc c;
    public final oyc d;
    public final oyc e;
    public final oyc f;

    public s24(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = hc3Var;
        this.b = eo3Var;
        this.c = a(g);
        this.d = a(h);
        this.e = a(i);
        this.f = a(j);
    }

    public final oyc a(qpb qpbVar) {
        my0 my0Var = new my0(this.b.b(), qpbVar, (byte) 2);
        ay3 ay3Var = xc4.a;
        return rn3.W(qgl.K(my0Var, gx3.u), this.a, nqe.a, null);
    }

    public final oyc b() {
        return this.e;
    }

    public final oyc c() {
        return this.c;
    }

    public final oyc d() {
        return this.f;
    }

    public final oyc e() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(boolean z, la3 la3Var) {
        p24 p24Var;
        if (la3Var instanceof p24) {
            p24Var = (p24) la3Var;
            int i2 = p24Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p24Var.x = i2 - Integer.MIN_VALUE;
            } else {
                p24Var = new p24(this, la3Var);
            }
        } else {
            p24Var = new p24(this, la3Var);
        }
        Object obj = p24Var.v;
        int i3 = p24Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 20);
            p24Var.x = 1;
            Object objE = jn4.E(this.b, fjVar, p24Var);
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
    public final Object g(la3 la3Var, String str, boolean z) {
        q24 q24Var;
        if (la3Var instanceof q24) {
            q24Var = (q24) la3Var;
            int i2 = q24Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q24Var.x = i2 - Integer.MIN_VALUE;
            } else {
                q24Var = new q24(this, la3Var);
            }
        } else {
            q24Var = new q24(this, la3Var);
        }
        Object obj = q24Var.v;
        int i3 = q24Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            f7 f7Var = new f7(z, str, ja3Var, (byte) 2);
            q24Var.x = 1;
            Object objE = jn4.E(this.b, f7Var, q24Var);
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
    public final Object h(la3 la3Var, String str, boolean z) {
        r24 r24Var;
        if (la3Var instanceof r24) {
            r24Var = (r24) la3Var;
            int i2 = r24Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r24Var.x = i2 - Integer.MIN_VALUE;
            } else {
                r24Var = new r24(this, la3Var);
            }
        } else {
            r24Var = new r24(this, la3Var);
        }
        Object obj = r24Var.v;
        int i3 = r24Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            f7 f7Var = new f7(z, str, ja3Var, (byte) 3);
            r24Var.x = 1;
            Object objE = jn4.E(this.b, f7Var, r24Var);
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
