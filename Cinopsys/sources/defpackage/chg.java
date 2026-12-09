package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class chg implements jjd {
    public final /* synthetic */ byte q;
    public final rr5 t;
    public final String u;
    public boolean v;

    public /* synthetic */ chg(rr5 rr5Var, String str, byte b) {
        this.q = b;
        this.t = rr5Var;
        this.u = str;
    }

    public final void c() {
        switch (this.q) {
            case 0:
                if (this.v) {
                    q7b.j0(21, "statement is closed");
                    throw null;
                }
                return;
            default:
                if (this.v) {
                    q7b.j0(21, "statement is closed");
                    throw null;
                }
                return;
        }
    }

    @Override // defpackage.jjd
    public void k() {
        c();
    }

    @Override // defpackage.jjd
    public void reset() {
        c();
    }
}
