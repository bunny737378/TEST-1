package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hu0 implements ay1 {
    public final gu0[] q;

    public hu0(gu0[] gu0VarArr) {
        this.q = gu0VarArr;
    }

    @Override // defpackage.ay1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (gu0 gu0Var : this.q) {
            md4 md4Var = gu0Var.z;
            if (md4Var == null) {
                e77.X("handle");
                throw null;
            }
            md4Var.a();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.q + ']';
    }
}
