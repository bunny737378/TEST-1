package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0l implements Cloneable {
    public final a1l q;
    public a1l t;

    public u0l(a1l a1lVar) {
        this.q = a1lVar;
        if (a1lVar.h()) {
            ds.i("Default instance must be immutable.");
            throw null;
        }
        this.t = a1lVar.n();
    }

    public final a1l a() {
        boolean zH = this.t.h();
        a1l a1lVar = this.t;
        if (zH) {
            a1lVar.getClass();
            p3l.b.a(a1lVar.getClass()).a(a1lVar);
            a1lVar.e();
            a1lVar = this.t;
        }
        a1lVar.getClass();
        if (a1l.i(a1lVar, true)) {
            return a1lVar;
        }
        throw new r4l();
    }

    public final void b() {
        if (this.t.h()) {
            return;
        }
        c();
    }

    public final void c() {
        a1l a1lVarN = this.q.n();
        p3l.b.a(a1lVarN.getClass()).f(a1lVarN, this.t);
        this.t = a1lVarN;
    }

    public final Object clone() {
        u0l u0lVar = (u0l) this.q.j(5);
        boolean zH = this.t.h();
        a1l a1lVar = this.t;
        if (zH) {
            a1lVar.getClass();
            p3l.b.a(a1lVar.getClass()).a(a1lVar);
            a1lVar.e();
            a1lVar = this.t;
        }
        u0lVar.t = a1lVar;
        return u0lVar;
    }
}
