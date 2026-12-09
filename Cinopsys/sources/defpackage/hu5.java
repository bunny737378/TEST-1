package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hu5 extends g1 implements Runnable {
    public h78 z;

    public hu5(h78 h78Var) {
        this.z = h78Var;
    }

    @Override // defpackage.i1
    public final void f() {
        this.z = null;
    }

    @Override // defpackage.i1
    public final String m() {
        h78 h78Var = this.z;
        if (h78Var == null) {
            return null;
        }
        return "delegate=[" + h78Var + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        h78 h78Var = this.z;
        if (h78Var != null) {
            p(h78Var);
        }
    }
}
