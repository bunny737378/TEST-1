package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class km7 {
    public final ckd a;
    public final sl1 b;
    public final y3a c;

    public km7(ckd ckdVar, sl1 sl1Var) {
        this.a = ckdVar;
        this.b = sl1Var;
        long[] jArr = cod.a;
        this.c = new y3a();
    }

    public final ut5 a(int i, Object obj, Object obj2) {
        y3a y3aVar = this.c;
        jm7 jm7Var = (jm7) y3aVar.g(obj);
        byte b = 11;
        if (jm7Var != null && jm7Var.c == i && e77.i(jm7Var.b, obj2)) {
            cz2 cz2Var = jm7Var.d;
            if (cz2Var != null) {
                return cz2Var;
            }
            cz2 cz2Var2 = new cz2(818252804, true, new oa0(jm7Var.e, jm7Var, b));
            jm7Var.d = cz2Var2;
            return cz2Var2;
        }
        jm7 jm7Var2 = new jm7(this, i, obj, obj2);
        y3aVar.m(obj, jm7Var2);
        cz2 cz2Var3 = jm7Var2.d;
        if (cz2Var3 != null) {
            return cz2Var3;
        }
        cz2 cz2Var4 = new cz2(818252804, true, new oa0(this, jm7Var2, b));
        jm7Var2.d = cz2Var4;
        return cz2Var4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        jm7 jm7Var = (jm7) this.c.g(obj);
        if (jm7Var != null) {
            return jm7Var.b;
        }
        lm7 lm7Var = (lm7) this.b.b();
        int iE = lm7Var.e(obj);
        if (iE != -1) {
            return lm7Var.c(iE);
        }
        return null;
    }
}
