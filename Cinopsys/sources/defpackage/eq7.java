package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eq7 implements mb6 {
    public final f4b A;
    public final f4b B;
    public l0h a;
    public final f0d b;
    public final e1g c;
    public final oj8 d;
    public m4h e;
    public final f4b f;
    public final f4b g;
    public dh7 h;
    public final f4b i;
    public b40 j;
    public final f4b k;
    public final f4b l;
    public final f4b m;
    public final f4b n;
    public final f4b o;
    public boolean p;
    public final f4b q;
    public final ud7 r;
    public final f4b s;
    public final f4b t;
    public gt5 u;
    public final ya3 v;
    public final ya3 w;
    public final ya3 x;
    public final xv y;
    public long z;

    public eq7(l0h l0hVar, f0d f0dVar, e1g e1gVar) {
        this.a = l0hVar;
        this.b = f0dVar;
        this.c = e1gVar;
        oj8 oj8Var = new oj8((byte) 11, false);
        b40 b40Var = c40.a;
        long j = h5h.b;
        c4h c4hVar = new c4h(b40Var, j, (h5h) null);
        oj8Var.t = c4hVar;
        oj8Var.u = new um4(b40Var, c4hVar.b);
        this.d = oj8Var;
        Boolean bool = Boolean.FALSE;
        this.f = tl8.B(bool);
        this.g = tl8.B(new cf4(0.0f));
        this.i = tl8.B(null);
        this.k = tl8.B(c76.q);
        this.l = tl8.B(bool);
        this.m = tl8.B(bool);
        this.n = tl8.B(bool);
        this.o = tl8.B(bool);
        this.p = true;
        this.q = tl8.B(Boolean.TRUE);
        this.r = new ud7(e1gVar);
        this.s = tl8.B(bool);
        this.t = tl8.B(bool);
        this.u = new et6((byte) 22);
        this.v = new ya3(this, (byte) 1);
        this.w = new ya3(this, (byte) 2);
        this.x = new ya3(this, (byte) 3);
        this.y = d26.c();
        this.z = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
        this.A = tl8.B(new h5h(j));
        this.B = tl8.B(new h5h(j));
    }

    @Override // defpackage.mb6
    public final float a() {
        return ((cf4) this.g.getValue()).q;
    }

    public final c76 b() {
        return (c76) this.k.getValue();
    }

    public final boolean c() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final dh7 d() {
        dh7 dh7Var = this.h;
        if (dh7Var == null || !dh7Var.w()) {
            return null;
        }
        return dh7Var;
    }

    public final v4h e() {
        return (v4h) this.i.getValue();
    }

    public final void f(long j) {
        this.B.setValue(new h5h(j));
    }

    public final void g(long j) {
        this.A.setValue(new h5h(j));
    }
}
