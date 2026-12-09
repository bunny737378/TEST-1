package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lx1 {
    public Object a;
    public ox1 b;
    public qad c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        ox1 ox1Var = this.b;
        if (ox1Var == null || !ox1Var.t.k(obj)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void b(Throwable th) {
        this.d = true;
        ox1 ox1Var = this.b;
        if (ox1Var == null || !ox1Var.t.l(th)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        qad qadVar;
        ox1 ox1Var = this.b;
        if (ox1Var != null) {
            nx1 nx1Var = ox1Var.t;
            if (!nx1Var.isDone()) {
                nx1Var.l(new d3("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 1));
            }
        }
        if (this.d || (qadVar = this.c) == null) {
            return;
        }
        qadVar.k(null);
    }
}
