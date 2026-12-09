package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qmb implements mmb {
    public ez q;
    public uw t;
    public boolean u;
    public final zn7 v;

    public qmb() {
        zn7 zn7Var = new zn7();
        zn7Var.e = this;
        zn7Var.c = pmb.q;
        this.v = zn7Var;
    }

    public final gt5 b() {
        ez ezVar = this.q;
        if (ezVar != null) {
            return ezVar;
        }
        e77.X("onTouchEvent");
        throw null;
    }

    public final zn7 d() {
        return this.v;
    }
}
