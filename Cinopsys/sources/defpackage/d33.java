package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d33 implements l33 {
    public final /* synthetic */ e33 a;

    public d33(e33 e33Var) {
        this.a = e33Var;
    }

    @Override // defpackage.l33
    public final void b(qe5 qe5Var) {
        e33 e33Var = this.a;
        synchronized (e33Var) {
            e33Var.d = true;
        }
        this.a.g(qe5Var);
    }

    @Override // defpackage.l33
    public final void a(oo0 oo0Var) {
    }
}
