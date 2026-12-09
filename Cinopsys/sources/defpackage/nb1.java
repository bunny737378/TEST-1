package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class nb1 {
    public final hc3 a;
    public final boolean b;
    public final eb1 c;
    public final eu0 d;
    public final f4b e;
    public final yz f;
    public final yz g;
    public final yz h;
    public final f4b i;
    public final f4b j;
    public kb9 k;
    public final HashMap l;
    public p4g m;

    public nb1(hc3 hc3Var, boolean z, eb1 eb1Var) {
        hc3Var.getClass();
        this.a = hc3Var;
        this.b = z;
        this.c = eb1Var;
        this.d = new eu0();
        this.e = tl8.B(null);
        this.f = bf3.a(0.0f);
        this.g = bf3.a(0.0f);
        this.h = bf3.a(0.0f);
        this.i = tl8.B(null);
        this.j = tl8.B(Boolean.FALSE);
        this.l = new HashMap();
    }

    public final void a() {
        if (!this.d.a() || ((Number) this.f.f.getValue()).floatValue() <= 0.5f) {
            b();
        } else {
            d(0.0f);
        }
    }

    public final void b() {
        eu0 eu0Var = this.d;
        if (eu0Var.a()) {
            boolean z = ((Number) this.f.d()).floatValue() > 0.5f && !this.b;
            eu0Var.e(false);
            kb9 kb9Var = this.k;
            if (kb9Var != null) {
                kb9Var.a(0.0f);
            }
            p4g p4gVar = this.m;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.m = i53.A(this.a, null, null, new lb1(this, null, z), 3);
        }
    }

    public final void c(qb1 qb1Var, x81 x81Var, boolean z) {
        qb1Var.getClass();
        s6 s6Var = qb1Var.a;
        eu0 eu0Var = this.d;
        if (eu0Var.b()) {
            return;
        }
        this.e.setValue(qb1Var);
        b1d b1dVar = (b1d) this.l.get(s6Var);
        if (b1dVar != null) {
            eu0Var.c.setValue(b1dVar);
        }
        this.i.setValue(null);
        this.j.setValue(Boolean.FALSE);
        this.c.p(s6Var, x81Var);
        eu0Var.e(true);
        p4g p4gVar = this.m;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.m = i53.A(this.a, null, null, new ch0(this, null, z), 3);
    }

    public final void d(float f) {
        i53.A(this.a, null, null, new mb1(this, f, null, (byte) 2), 3);
    }

    public final void e() {
        if (this.d.b.e() || this.g.e()) {
            return;
        }
        d(((Number) this.f.f.getValue()).floatValue() > 0.5f ? 0.0f : 1.0f);
    }
}
