package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z83 {
    public static final qpb b = new qpb("content_types_trakt");
    public static final qpb c = new qpb("content_types_simkl");
    public static final qpb d = new qpb("content_types_order_trakt");
    public static final qpb e = new qpb("content_types_order_simkl");
    public static final qpb f = new qpb("content_types_mdblist");
    public static final qpb g = new qpb("content_types_order_mdblist");
    public static final qpb h = new qpb("content_types_wetrakr");
    public static final qpb i = new qpb("content_types_order_wetrakr");
    public final eo3 a;

    public z83(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
    }

    public static qpb a(wv0 wv0Var) {
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return b;
        }
        if (iOrdinal == 1) {
            return c;
        }
        if (iOrdinal == 2) {
            return f;
        }
        if (iOrdinal == 3) {
            return h;
        }
        qp3.c();
        return null;
    }

    public static qpb b(wv0 wv0Var) {
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return d;
        }
        if (iOrdinal == 1) {
            return e;
        }
        if (iOrdinal == 2) {
            return g;
        }
        if (iOrdinal == 3) {
            return i;
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(wv0 wv0Var, String str, la3 la3Var) {
        w83 w83Var;
        if (la3Var instanceof w83) {
            w83Var = (w83) la3Var;
            int i2 = w83Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w83Var.x = i2 - Integer.MIN_VALUE;
            } else {
                w83Var = new w83(this, la3Var);
            }
        } else {
            w83Var = new w83(this, la3Var);
        }
        Object obj = w83Var.v;
        int i3 = w83Var.x;
        if (i3 == 0) {
            d26.N(obj);
            x83 x83Var = new x83(this, wv0Var, str, null, (byte) 0);
            w83Var.x = 1;
            Object objE = jn4.E(this.a, x83Var, w83Var);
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
    public final Object d(wv0 wv0Var, String str, la3 la3Var) {
        y83 y83Var;
        if (la3Var instanceof y83) {
            y83Var = (y83) la3Var;
            int i2 = y83Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y83Var.x = i2 - Integer.MIN_VALUE;
            } else {
                y83Var = new y83(this, la3Var);
            }
        } else {
            y83Var = new y83(this, la3Var);
        }
        Object obj = y83Var.v;
        int i3 = y83Var.x;
        if (i3 == 0) {
            d26.N(obj);
            x83 x83Var = new x83(this, wv0Var, str, null, (byte) 1);
            y83Var.x = 1;
            Object objE = jn4.E(this.a, x83Var, y83Var);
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
