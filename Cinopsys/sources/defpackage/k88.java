package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k88 extends d3a {
    public final kjk l;
    public ns7 m;
    public lbb n;

    public k88(kjk kjkVar) {
        this.l = kjkVar;
        if (kjkVar.a == null) {
            kjkVar.a = this;
        } else {
            ds.r("There is already a listener registered");
            throw null;
        }
    }

    @Override // defpackage.d3a
    public final void e() {
        kjk kjkVar = this.l;
        kjkVar.b = true;
        kjkVar.d = false;
        kjkVar.c = false;
        kjkVar.i.drainPermits();
        kjkVar.d();
    }

    @Override // defpackage.d3a
    public final void f() {
        this.l.b = false;
    }

    @Override // defpackage.d3a
    public final void h(cla claVar) {
        super.h(claVar);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        ns7 ns7Var = this.m;
        lbb lbbVar = this.n;
        if (ns7Var == null || lbbVar == null) {
            return;
        }
        super.h(lbbVar);
        d(ns7Var, lbbVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
