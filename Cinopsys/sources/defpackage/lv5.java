package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class lv5 implements Cloneable {
    public final rv5 q;
    public rv5 t;

    public lv5(rv5 rv5Var) {
        this.q = rv5Var;
        if (rv5Var.f()) {
            ds.i("Default instance must be immutable.");
            throw null;
        }
        this.t = rv5Var.h();
    }

    public static void d(agc agcVar, int i) {
        String str = "Element at index " + (agcVar.u - i) + " is null.";
        for (int i2 = agcVar.u - 1; i2 >= i; i2--) {
            agcVar.remove(i2);
        }
        throw new NullPointerException(str);
    }

    public final rv5 a() {
        rv5 rv5VarB = b();
        rv5VarB.getClass();
        if (rv5.e(rv5VarB, true)) {
            return rv5VarB;
        }
        throw new soi();
    }

    public final rv5 b() {
        boolean zF = this.t.f();
        rv5 rv5Var = this.t;
        if (!zF) {
            return rv5Var;
        }
        rv5Var.getClass();
        xfc xfcVar = xfc.b;
        xfcVar.getClass();
        xfcVar.a(rv5Var.getClass()).b(rv5Var);
        rv5Var.g();
        return this.t;
    }

    public final void c() {
        if (this.t.f()) {
            return;
        }
        rv5 rv5VarH = this.q.h();
        rv5 rv5Var = this.t;
        xfc xfcVar = xfc.b;
        xfcVar.getClass();
        xfcVar.a(rv5VarH.getClass()).a(rv5VarH, rv5Var);
        this.t = rv5VarH;
    }

    public final Object clone() {
        lv5 lv5Var = (lv5) this.q.b(5);
        lv5Var.t = b();
        return lv5Var;
    }
}
