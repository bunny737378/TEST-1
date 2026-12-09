package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z6a {
    public static final qpb d = new qpb("default_bottom_tab");
    public static final qpb e = new qpb("default_media_tab");
    public final eo3 a;
    public final oyc b;
    public final oyc c;

    public z6a(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        bg9 bg9Var = new bg9(eo3Var.b(), (byte) 18);
        ay3 ay3Var = xc4.a;
        rg5 rg5VarK = qgl.K(bg9Var, gx3.u);
        a7a a7aVar = new a7a(new r6a(), false);
        jy1 jy1Var = nqe.a;
        oyc oycVarW = rn3.W(rg5VarK, hc3Var, jy1Var, a7aVar);
        this.b = oycVarW;
        this.c = rn3.W(new ob2(oycVarW, (byte) 1), hc3Var, jy1Var, new r6a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(lw3 lw3Var, la3 la3Var) {
        s6a s6aVar;
        if (la3Var instanceof s6a) {
            s6aVar = (s6a) la3Var;
            int i = s6aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                s6aVar.x = i - Integer.MIN_VALUE;
            } else {
                s6aVar = new s6a(this, la3Var);
            }
        } else {
            s6aVar = new s6a(this, la3Var);
        }
        Object obj = s6aVar.v;
        int i2 = s6aVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            t6a t6aVar = new t6a(lw3Var, ja3Var, (byte) 0);
            s6aVar.x = 1;
            Object objE = jn4.E(this.a, t6aVar, s6aVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(mx3 mx3Var, la3 la3Var) {
        u6a u6aVar;
        if (la3Var instanceof u6a) {
            u6aVar = (u6a) la3Var;
            int i = u6aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                u6aVar.x = i - Integer.MIN_VALUE;
            } else {
                u6aVar = new u6a(this, la3Var);
            }
        } else {
            u6aVar = new u6a(this, la3Var);
        }
        Object obj = u6aVar.v;
        int i2 = u6aVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            t6a t6aVar = new t6a(mx3Var, ja3Var, b);
            u6aVar.x = 1;
            Object objE = jn4.E(this.a, t6aVar, u6aVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
