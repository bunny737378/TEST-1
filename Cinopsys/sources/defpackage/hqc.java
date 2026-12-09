package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hqc {
    public final ti2 a;
    public final b4b b;
    public final b4b c;
    public final float[] d;
    public final b4b e;
    public final b4b f;
    public final b4b g;
    public final b4b h;
    public final c4b i;
    public final b4b j;
    public final b4b k;
    public final f4b l;
    public final f4b m;
    public final f4b n;
    public final f4b o;
    public final b4b p;
    public final b4b q;

    public hqc(float f, float f2, ti2 ti2Var) {
        this.a = ti2Var;
        float fFloatValue = ((Number) zsk.y(Float.valueOf(f), ti2Var)).floatValue();
        float fFloatValue2 = ((Number) zsk.y(Float.valueOf(f2), ti2Var)).floatValue();
        this.b = new b4b(Math.min(fFloatValue, fFloatValue2));
        this.c = new b4b(Math.max(fFloatValue, fFloatValue2));
        this.d = new float[0];
        this.e = new b4b(0.0f);
        this.f = new b4b(0.0f);
        this.g = new b4b(0.0f);
        this.h = new b4b(0.0f);
        this.i = new c4b(0);
        this.j = new b4b(0.0f);
        this.k = new b4b(0.0f);
        Boolean bool = Boolean.FALSE;
        this.l = tl8.B(bool);
        this.m = tl8.B(bool);
        this.n = tl8.B(bool);
        this.o = tl8.B(bool);
        this.p = new b4b(0.0f);
        this.q = new b4b(0.0f);
    }

    public final float a() {
        ti2 ti2Var = this.a;
        return uuf.f(ti2Var.a, ti2Var.b, this.c.h());
    }

    public final float b() {
        ti2 ti2Var = this.a;
        return uuf.f(ti2Var.a, ti2Var.b, this.b.h());
    }

    public final int c() {
        return (int) Math.floor((1.0f - b()) * 0.0f);
    }

    public final int d() {
        return (int) Math.floor(a() * 0.0f);
    }

    public final boolean e() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final void f(boolean z, float f, gt5 gt5Var) {
        long jD;
        ti2 ti2Var = this.a;
        float f2 = ti2Var.b;
        float f3 = ti2Var.a;
        b4b b4bVar = this.b;
        b4b b4bVar2 = this.c;
        b4b b4bVar3 = this.k;
        b4b b4bVar4 = this.p;
        b4b b4bVar5 = this.q;
        b4b b4bVar6 = this.j;
        float[] fArr = this.d;
        if (z) {
            b4bVar6.i(b4bVar6.h() + f);
            b4bVar3.i(g(b4bVar5.h(), b4bVar4.h(), b4bVar2.h()));
            float fT = zsk.t(b4bVar6.h(), b4bVar5.h(), b4bVar3.h());
            float fG = uuf.g(tl8.w(ti2Var.a, ti2Var.b, uuf.f(b4bVar5.h(), b4bVar4.h(), fT)), fArr, f3, f2);
            float fH = b4bVar2.h();
            if (fG > fH) {
                fG = fH;
            }
            jD = uuf.d(fG, b4bVar2.h());
        } else {
            b4bVar3.i(b4bVar3.h() + f);
            b4bVar6.i(g(b4bVar5.h(), b4bVar4.h(), b4bVar.h()));
            float fT2 = zsk.t(b4bVar3.h(), b4bVar6.h(), b4bVar4.h());
            float fG2 = uuf.g(tl8.w(ti2Var.a, ti2Var.b, uuf.f(b4bVar5.h(), b4bVar4.h(), fT2)), fArr, f3, f2);
            float fH2 = b4bVar.h();
            float fH3 = b4bVar.h();
            if (fG2 < fH3) {
                fG2 = fH3;
            }
            jD = uuf.d(fH2, fG2);
        }
        if (jD == uuf.d(b4bVar.h(), b4bVar2.h())) {
            return;
        }
        if (gt5Var != null) {
            gt5Var.j(new vuf(jD));
        } else {
            i(vuf.b(jD));
            h(vuf.a(jD));
        }
    }

    public final float g(float f, float f2, float f3) {
        ti2 ti2Var = this.a;
        return tl8.w(f, f2, uuf.f(ti2Var.a, ti2Var.b, f3));
    }

    public final void h(float f) {
        float fH = this.b.h();
        ti2 ti2Var = this.a;
        float f2 = ti2Var.b;
        this.c.i(uuf.g(zsk.t(f, fH, f2), this.d, ti2Var.a, f2));
    }

    public final void i(float f) {
        ti2 ti2Var = this.a;
        float f2 = ti2Var.a;
        this.b.i(uuf.g(zsk.t(f, f2, this.c.h()), this.d, f2, ti2Var.b));
    }

    public final void j() {
        float fMax = Math.max(this.i.h() - (this.g.h() / 2.0f), 0.0f);
        float fMin = Math.min(this.e.h() / 2.0f, fMax);
        if (((Boolean) this.l.getValue()).booleanValue()) {
            return;
        }
        b4b b4bVar = this.q;
        b4bVar.i(fMin);
        b4b b4bVar2 = this.p;
        b4bVar2.i(fMax);
        this.j.i(g(b4bVar.h(), b4bVar2.h(), this.b.h()));
        this.k.i(g(b4bVar.h(), b4bVar2.h(), this.c.h()));
    }
}
