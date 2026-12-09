package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class py extends TextPaint {
    public xv a;
    public j0h b;
    public byte c;
    public wie d;
    public wl2 e;
    public xo1 f;
    public m14 g;
    public ysf h;
    public qh4 i;

    public final xv a() {
        xv xvVar = this.a;
        if (xvVar != null) {
            return xvVar;
        }
        xv xvVar2 = new xv(this);
        this.a = xvVar2;
        return xvVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (i == this.c) {
            return;
        }
        a().e(i);
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    public final void c(final xo1 xo1Var, final long j, float f) {
        if (xo1Var == null) {
            this.g = null;
            this.f = null;
            this.h = null;
            setShader(null);
            return;
        }
        if (xo1Var instanceof h1g) {
            d(e9e.w(f, ((h1g) xo1Var).a));
            return;
        }
        if (!(xo1Var instanceof pie)) {
            qp3.c();
            return;
        }
        if (e77.i(this.f, xo1Var)) {
            ysf ysfVar = this.h;
            if (!(ysfVar == null ? false : ysf.a(ysfVar.a, j))) {
                if (j != 9205357640488583168L) {
                    this.f = xo1Var;
                    this.h = new ysf(j);
                    this.g = gzf.a(new et5() { // from class: oy
                        @Override // defpackage.et5
                        public final Object b() {
                            return ((pie) xo1Var).b(j);
                        }
                    });
                }
            }
        } else if (j != 9205357640488583168L) {
            this.f = xo1Var;
            this.h = new ysf(j);
            this.g = gzf.a(new et5() { // from class: oy
                @Override // defpackage.et5
                public final Object b() {
                    return ((pie) xo1Var).b(j);
                }
            });
        }
        xv xvVarA = a();
        m14 m14Var = this.g;
        xvVarA.j(m14Var != null ? (Shader) m14Var.getValue() : null);
        this.e = null;
        u6e.j0(this, f);
    }

    public final void d(long j) {
        wl2 wl2Var = this.e;
        if ((wl2Var == null ? false : ili.a(wl2Var.a, j)) || j == 16) {
            return;
        }
        this.e = new wl2(j);
        setColor(rn3.Y(j));
        this.g = null;
        this.f = null;
        this.h = null;
        setShader(null);
    }

    public final void e(qh4 qh4Var) {
        if (qh4Var == null || e77.i(this.i, qh4Var)) {
            return;
        }
        this.i = qh4Var;
        if (qh4Var.equals(zb5.a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(qh4Var instanceof gdg)) {
            qp3.c();
            return;
        }
        a().n(1);
        gdg gdgVar = (gdg) qh4Var;
        a().m(gdgVar.a);
        xv xvVarA = a();
        xvVarA.a.setStrokeMiter(gdgVar.b);
        a().l(gdgVar.d);
        a().k(gdgVar.c);
        a().i(gdgVar.e);
    }

    public final void f(wie wieVar) {
        if (wieVar == null || e77.i(this.d, wieVar)) {
            return;
        }
        this.d = wieVar;
        if (wieVar.equals(wie.d)) {
            clearShadowLayer();
            return;
        }
        wie wieVar2 = this.d;
        float f = wieVar2.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (wieVar2.b >> 32)), Float.intBitsToFloat((int) (this.d.b & 4294967295L)), rn3.Y(this.d.a));
    }

    public final void g(j0h j0hVar) {
        if (j0hVar == null || e77.i(this.b, j0hVar)) {
            return;
        }
        this.b = j0hVar;
        int i = j0hVar.a;
        setUnderlineText((i | 1) == i);
        int i2 = this.b.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
