package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mw5 implements t5g {
    public final jyg a;

    public mw5(jyg jygVar) {
        this.a = jygVar;
    }

    @Override // defpackage.t5g
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.t5g
    public final boolean b(ar0 ar0Var) {
        int i = ar0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.b(ar0Var.a);
        return true;
    }
}
