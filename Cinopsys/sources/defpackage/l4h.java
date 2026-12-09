package defpackage;

import android.graphics.Rect;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l4h implements jkb {
    public final gt a;
    public final ai2 b;
    public final ps c;
    public final ps d;
    public boolean e;
    public gt5 f;
    public gt5 g;
    public c4h h;
    public ww6 i;
    public final ArrayList j;
    public final zj7 k;
    public Rect l;
    public final xh3 m;
    public final h4a n;
    public m70 o;
    public boolean p;

    public l4h(gt gtVar, gt gtVar2, ps psVar, ps psVar2) {
        ai2 ai2Var = new ai2(gtVar);
        this.a = gtVar;
        this.b = ai2Var;
        this.c = psVar;
        this.d = psVar2;
        this.f = new j4h((byte) 2);
        this.g = new j4h((byte) 3);
        this.h = new c4h(4, h5h.b, "");
        this.i = ww6.g;
        this.j = new ArrayList();
        this.k = e77.H(ip7.u, new qie(this, (byte) 9));
        this.m = new xh3(gtVar2, ai2Var);
        this.n = new h4a(0, new k4h[16]);
    }

    @Override // defpackage.jkb
    public final void a() {
        i(k4h.t);
    }

    @Override // defpackage.jkb
    public final void b() {
        i(k4h.v);
    }

    @Override // defpackage.jkb
    public final void c(c4h c4hVar, ana anaVar, u4h u4hVar, uw uwVar, b1d b1dVar, b1d b1dVar2) {
        xh3 xh3Var = this.m;
        synchronized (xh3Var.c) {
            xh3Var.j = c4hVar;
            xh3Var.l = anaVar;
            xh3Var.k = u4hVar;
            xh3Var.m = uwVar;
            xh3Var.n = b1dVar;
            xh3Var.o = b1dVar2;
            if (xh3Var.e || xh3Var.d) {
                xh3Var.a();
            }
        }
    }

    @Override // defpackage.jkb
    public final void d() {
        this.e = false;
        this.f = new j4h((byte) 0);
        this.g = new j4h((byte) 1);
        this.l = null;
        i(k4h.u);
    }

    @Override // defpackage.jkb
    public final void e(c4h c4hVar, c4h c4hVar2) {
        boolean z = (h5h.c(this.h.b, c4hVar2.b) && e77.i(this.h.c, c4hVar2.c)) ? false : true;
        this.h = c4hVar2;
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            x0d x0dVar = (x0d) ((WeakReference) this.j.get(i)).get();
            if (x0dVar != null) {
                x0dVar.d(c4hVar2);
            }
        }
        xh3 xh3Var = this.m;
        synchronized (xh3Var.c) {
            xh3Var.j = null;
            xh3Var.l = null;
            xh3Var.k = null;
            xh3Var.m = tw.E;
            xh3Var.n = null;
            xh3Var.o = null;
        }
        if (e77.i(c4hVar, c4hVar2)) {
            if (z) {
                ai2 ai2Var = this.b;
                int iG = h5h.g(c4hVar2.b);
                int iF = h5h.f(c4hVar2.b);
                h5h h5hVar = this.h.c;
                int iG2 = h5hVar != null ? h5h.g(h5hVar.a) : -1;
                h5h h5hVar2 = this.h.c;
                ((InputMethodManager) ((zj7) ai2Var.u).getValue()).updateSelection((gt) ai2Var.t, iG, iF, iG2, h5hVar2 != null ? h5h.f(h5hVar2.a) : -1);
                return;
            }
            return;
        }
        if (c4hVar != null && (!e77.i(c4hVar.a.t, c4hVar2.a.t) || (h5h.c(c4hVar.b, c4hVar2.b) && !e77.i(c4hVar.c, c4hVar2.c)))) {
            ai2 ai2Var2 = this.b;
            ((InputMethodManager) ((zj7) ai2Var2.u).getValue()).restartInput((gt) ai2Var2.t);
            return;
        }
        int size2 = this.j.size();
        for (int i2 = 0; i2 < size2; i2++) {
            x0d x0dVar2 = (x0d) ((WeakReference) this.j.get(i2)).get();
            if (x0dVar2 != null) {
                x0dVar2.e(this.h, this.b);
            }
        }
    }

    @Override // defpackage.jkb
    public final void f() {
        i(k4h.w);
    }

    @Override // defpackage.jkb
    public final void g(c4h c4hVar, ww6 ww6Var, dng dngVar, ya3 ya3Var) {
        this.e = true;
        this.h = c4hVar;
        this.i = ww6Var;
        this.f = dngVar;
        this.g = ya3Var;
        i(k4h.t);
    }

    @Override // defpackage.jkb
    public final void h(b1d b1dVar) {
        Rect rect;
        this.l = new Rect(ul8.R(b1dVar.a), ul8.R(b1dVar.b), ul8.R(b1dVar.c), ul8.R(b1dVar.d));
        if (!this.j.isEmpty() || (rect = this.l) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void i(k4h k4hVar) {
        boolean z = k4hVar.q;
        this.n.b(k4hVar);
        m70 m70Var = this.o;
        ps psVar = this.d;
        if (m70Var == null) {
            this.p = z;
            if (z) {
                psVar = this.c;
            }
            m70 m70Var2 = new m70(this, (byte) 7);
            this.o = m70Var2;
            psVar.execute(m70Var2);
            return;
        }
        if (!this.p || z) {
            return;
        }
        this.p = false;
        m70 m70Var3 = new m70(this, (byte) 7);
        this.o = m70Var3;
        psVar.execute(m70Var3);
    }
}
