package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class mv implements jkb {
    public pp7 a;
    public p4g b;
    public fq7 c;
    public roe d;

    @Override // defpackage.jkb
    public final void a() {
        j(null);
    }

    @Override // defpackage.jkb
    public final void b() {
        e1g e1gVar;
        pp7 pp7Var = this.a;
        if (pp7Var == null || (e1gVar = (e1g) bki.p(pp7Var, x13.m)) == null) {
            return;
        }
        ((e04) e1gVar).b();
    }

    @Override // defpackage.jkb
    public final void c(c4h c4hVar, ana anaVar, u4h u4hVar, uw uwVar, b1d b1dVar, b1d b1dVar2) {
        fq7 fq7Var = this.c;
        if (fq7Var != null) {
            yp7 yp7Var = fq7Var.m;
            synchronized (yp7Var.c) {
                yp7Var.j = c4hVar;
                yp7Var.l = anaVar;
                yp7Var.k = u4hVar;
                yp7Var.m = b1dVar;
                yp7Var.n = b1dVar2;
                if (yp7Var.e || yp7Var.d) {
                    yp7Var.a();
                }
            }
        }
    }

    @Override // defpackage.jkb
    public final void d() throws Throwable {
        p4g p4gVar = this.b;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.b = null;
        c4a c4aVarI = i();
        if (c4aVarI != null) {
            ((roe) c4aVarI).k();
        }
    }

    @Override // defpackage.jkb
    public final void e(c4h c4hVar, c4h c4hVar2) {
        fq7 fq7Var = this.c;
        if (fq7Var != null) {
            boolean z = (h5h.c(fq7Var.h.b, c4hVar2.b) && e77.i(fq7Var.h.c, c4hVar2.c)) ? false : true;
            fq7Var.h = c4hVar2;
            int size = fq7Var.j.size();
            for (int i = 0; i < size; i++) {
                y0d y0dVar = (y0d) ((WeakReference) fq7Var.j.get(i)).get();
                if (y0dVar != null) {
                    y0dVar.g = c4hVar2;
                }
            }
            yp7 yp7Var = fq7Var.m;
            synchronized (yp7Var.c) {
                yp7Var.j = null;
                yp7Var.l = null;
                yp7Var.k = null;
                yp7Var.m = null;
                yp7Var.n = null;
            }
            if (e77.i(c4hVar, c4hVar2)) {
                if (z) {
                    j27 j27Var = fq7Var.b;
                    int iG = h5h.g(c4hVar2.b);
                    int iF = h5h.f(c4hVar2.b);
                    h5h h5hVar = fq7Var.h.c;
                    int iG2 = h5hVar != null ? h5h.g(h5hVar.a) : -1;
                    h5h h5hVar2 = fq7Var.h.c;
                    j27Var.u().updateSelection((View) j27Var.t, iG, iF, iG2, h5hVar2 != null ? h5h.f(h5hVar2.a) : -1);
                    return;
                }
                return;
            }
            if (c4hVar != null && (!e77.i(c4hVar.a.t, c4hVar2.a.t) || (h5h.c(c4hVar.b, c4hVar2.b) && !e77.i(c4hVar.c, c4hVar2.c)))) {
                j27 j27Var2 = fq7Var.b;
                j27Var2.u().restartInput((View) j27Var2.t);
                return;
            }
            int size2 = fq7Var.j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                y0d y0dVar2 = (y0d) ((WeakReference) fq7Var.j.get(i2)).get();
                if (y0dVar2 != null) {
                    c4h c4hVar3 = fq7Var.h;
                    j27 j27Var3 = fq7Var.b;
                    if (y0dVar2.k) {
                        y0dVar2.g = c4hVar3;
                        if (y0dVar2.i) {
                            j27Var3.u().updateExtractedText((View) j27Var3.t, y0dVar2.h, fcb.U(c4hVar3));
                        }
                        h5h h5hVar3 = c4hVar3.c;
                        long j = c4hVar3.b;
                        int iG3 = h5hVar3 != null ? h5h.g(h5hVar3.a) : -1;
                        h5h h5hVar4 = c4hVar3.c;
                        j27Var3.u().updateSelection((View) j27Var3.t, h5h.g(j), h5h.f(j), iG3, h5hVar4 != null ? h5h.f(h5hVar4.a) : -1);
                    }
                }
            }
        }
    }

    @Override // defpackage.jkb
    public final void f() {
        e1g e1gVar;
        pp7 pp7Var = this.a;
        if (pp7Var == null || (e1gVar = (e1g) bki.p(pp7Var, x13.m)) == null) {
            return;
        }
        ((e04) e1gVar).a();
    }

    @Override // defpackage.jkb
    public final void g(c4h c4hVar, ww6 ww6Var, dng dngVar, ya3 ya3Var) {
        j(new p9(c4hVar, this, ww6Var, dngVar, ya3Var, (byte) 3));
    }

    @Override // defpackage.jkb
    public final void h(b1d b1dVar) {
        Rect rect;
        fq7 fq7Var = this.c;
        if (fq7Var != null) {
            fq7Var.l = new Rect(ul8.R(b1dVar.a), ul8.R(b1dVar.b), ul8.R(b1dVar.c), ul8.R(b1dVar.d));
            if (!fq7Var.j.isEmpty() || (rect = fq7Var.l) == null) {
                return;
            }
            fq7Var.a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    public final c4a i() {
        roe roeVar = this.d;
        if (roeVar != null) {
            return roeVar;
        }
        if (!mdg.a) {
            return null;
        }
        roe roeVarA = soe.a(0, 2, hp1.u);
        this.d = roeVarA;
        return roeVarA;
    }

    public final void j(p9 p9Var) {
        pp7 pp7Var = this.a;
        if (pp7Var == null) {
            return;
        }
        p4g p4gVarA = null;
        kd kdVar = new kd((Object) p9Var, (Object) this, (Object) pp7Var, (ja3) p4gVarA, (byte) 1);
        if (pp7Var.F) {
            p4gVarA = i53.A(pp7Var.h1(), null, lc3.v, new nq6((byte) 5, (ja3) p4gVarA, (Object) pp7Var, (Object) kdVar), 1);
        }
        this.b = p4gVarA;
    }

    public final void k(pp7 pp7Var) {
        pp7 pp7Var2 = this.a;
        if (pp7Var2 != pp7Var) {
            m17.c("Expected textInputModifierNode to be " + pp7Var + " but was " + pp7Var2);
        }
        this.a = null;
    }
}
