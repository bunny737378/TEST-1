package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c6a {
    public final bh a;
    public boolean b;
    public boolean c = true;
    public final m6a d = new m6a();
    public final q3a e = bsa.a();
    public final q3a f = bsa.a();
    public final q3a g = bsa.a();

    public c6a(bh bhVar) {
        this.a = bhVar;
    }

    public static void a(c6a c6aVar, e6a e6aVar) {
        c6aVar.getClass();
        e6aVar.getClass();
        c6aVar.d();
        if (c6aVar.f.a(e6aVar)) {
            m6a m6aVar = c6aVar.d;
            m6aVar.getClass();
            if (e6aVar.g != null) {
                vbd.r(e6aVar, "' is already registered with a dispatcher", "Handler '");
                return;
            }
            m6aVar.e.addFirst(e6aVar);
            e6aVar.g = c6aVar;
            m6aVar.b();
        }
    }

    public final void b(l6a l6aVar) {
        d();
        if (this.g.a(l6aVar)) {
            this.d.a(this, l6aVar, -1);
        }
    }

    public final void c(yna ynaVar, int i) {
        d();
        if (i != 1 && i != 0) {
            ds.g(bjb.C(i, "Unsupported priority value: "));
        } else if (this.g.a(ynaVar)) {
            this.d.a(this, ynaVar, i);
        }
    }

    public final void d() {
        if (this.b) {
            ds.r("This NavigationEventDispatcher has already been disposed and cannot be used.");
        }
    }

    public final void e(l6a l6aVar, b6a b6aVar) {
        d();
        if (this.c) {
            m6a m6aVar = this.d;
            m6aVar.getClass();
            if (m6aVar.g == 0) {
                e6a e6aVarC = m6aVar.c(-1);
                m6aVar.f = e6aVarC;
                m6aVar.g = -1;
                m6aVar.h = l6aVar;
                if (b6aVar != null) {
                    if (e6aVarC != null) {
                        e6aVarC.d = new p6a(b6aVar, -1);
                        e6aVarC.f(b6aVar);
                    }
                    m6aVar.a.n(null, new p6a(b6aVar, -1));
                }
            }
        }
    }
}
