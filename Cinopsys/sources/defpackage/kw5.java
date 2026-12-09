package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kw5 implements t5g {
    public final wvi a;
    public final jyg b;

    public kw5(wvi wviVar, jyg jygVar) {
        this.a = wviVar;
        this.b = jygVar;
    }

    @Override // defpackage.t5g
    public final boolean a(Exception exc) {
        this.b.a(exc);
        return true;
    }

    @Override // defpackage.t5g
    public final boolean b(ar0 ar0Var) {
        if (ar0Var.b == 4 && !this.a.a(ar0Var)) {
            String str = ar0Var.c;
            if (str != null) {
                this.b.a.l(new rq0(ar0Var.e, ar0Var.f, str));
                return true;
            }
            vbd.s("Null token");
        }
        return false;
    }
}
