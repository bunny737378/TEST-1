package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d63 {
    public static final String a = df8.g("ConstraintTrkngWrkr");

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(na6 na6Var, bdk bdkVar, la3 la3Var) {
        c63 c63Var;
        if (la3Var instanceof c63) {
            c63Var = (c63) la3Var;
            int i = c63Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                c63Var.w = i - Integer.MIN_VALUE;
            } else {
                c63Var = new c63(la3Var);
            }
        } else {
            c63Var = new c63(la3Var);
        }
        Object objV = c63Var.v;
        int i2 = c63Var.w;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objV);
            b63 b63Var = new b63(new kh5(na6Var.d(bdkVar), new tf1(bdkVar, ja3Var, (byte) 4), (byte) 2), (byte) 0);
            c63Var.w = 1;
            objV = bf3.v(b63Var, c63Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        return new Integer(((l63) objV).a);
    }
}
