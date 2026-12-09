package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class l6a {
    public c6a a;
    public boolean b;

    public final void a() {
        c6a c6aVar = this.a;
        if (c6aVar == null) {
            return;
        }
        if (!this.b) {
            c6aVar.e(this, null);
        }
        c6aVar.d();
        if (c6aVar.c) {
            m6a m6aVar = c6aVar.d;
            bh bhVar = c6aVar.a;
            if (bhVar == null) {
                bhVar = null;
            }
            m6aVar.getClass();
            if (equals(m6aVar.h) && -1 == m6aVar.g) {
                e6a e6aVarC = m6aVar.f;
                if (e6aVarC == null) {
                    e6aVarC = m6aVar.c(-1);
                }
                m6aVar.f = null;
                m6aVar.g = 0;
                m6aVar.h = null;
                o6a o6aVar = o6a.a;
                if (e6aVarC != null) {
                    e6aVarC.d = o6aVar;
                    e6aVarC.d();
                } else if (bhVar != null) {
                    ((goa) bhVar.t).a.run();
                }
                m6aVar.a.n(null, o6aVar);
            }
        }
        this.b = false;
    }

    public void d() {
    }

    public void b(boolean z) {
    }

    public void c(boolean z) {
    }
}
