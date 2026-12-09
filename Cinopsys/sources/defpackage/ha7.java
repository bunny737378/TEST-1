package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ha7 {
    public static final ga7 d = new ga7(new oa7(false, false, true, "    ", "type", true, ig2.u, true, 400), r9e.a);
    public final oa7 a;
    public final bm2 b;
    public final n14 c = new n14((byte) 0);

    public ha7(oa7 oa7Var, bm2 bm2Var) {
        this.a = oa7Var;
        this.b = bm2Var;
    }

    public final Object a(id7 id7Var, wa7 wa7Var) {
        id7Var.getClass();
        wa7Var.getClass();
        return e9e.A(this, wa7Var, id7Var, null);
    }

    public final Object b(id7 id7Var, String str) {
        id7Var.getClass();
        str.getClass();
        mcg mcgVarD = dtk.d(this, str);
        Object objE = new ubg(this, rq7.OBJ, mcgVarD, id7Var.e(), null).e(id7Var);
        mcgVarD.r();
        return objE;
    }

    public final String c(id7 id7Var, Object obj) {
        id7Var.getClass();
        xv2 xv2Var = new xv2((byte) 8);
        xv2Var.u = o42.u.f(128);
        try {
            nal.m(this, xv2Var, id7Var, obj);
            return xv2Var.toString();
        } finally {
            o42 o42Var = o42.u;
            char[] cArr = (char[]) xv2Var.u;
            o42Var.getClass();
            cArr.getClass();
            o42Var.e(cArr);
        }
    }

    public final wa7 d(String str) {
        str.getClass();
        return (wa7) b(ab7.a, str);
    }
}
