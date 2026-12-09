package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k2b implements xa9 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final dsa e;
    public final int f;
    public final int g;
    public final int h;
    public final bb9 i;
    public final bb9 j;
    public final float k;
    public final int l;
    public final boolean m;
    public final akd n;
    public final xa9 o;
    public final boolean p;
    public final List q;
    public final List r;
    public final hc3 s;
    public final w04 t;
    public final long u;

    public k2b(List list, int i, int i2, int i3, dsa dsaVar, int i4, int i5, int i6, bb9 bb9Var, bb9 bb9Var2, float f, int i7, boolean z, akd akdVar, xa9 xa9Var, boolean z2, List list2, List list3, hc3 hc3Var, w04 w04Var, long j) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = dsaVar;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = bb9Var;
        this.j = bb9Var2;
        this.k = f;
        this.l = i7;
        this.m = z;
        this.n = akdVar;
        this.o = xa9Var;
        this.p = z2;
        this.q = list2;
        this.r = list3;
        this.s = hc3Var;
        this.t = w04Var;
        this.u = j;
    }

    @Override // defpackage.xa9
    public final int a() {
        return this.o.a();
    }

    @Override // defpackage.xa9
    public final int b() {
        return this.o.b();
    }

    @Override // defpackage.xa9
    public final Map c() {
        return this.o.c();
    }

    @Override // defpackage.xa9
    public final void d() {
        this.o.d();
    }

    @Override // defpackage.xa9
    public final gt5 e() {
        return this.o.e();
    }

    @Override // defpackage.xa9
    public final ut5 f() {
        return this.o.f();
    }

    @Override // defpackage.xa9
    public final gt5 g() {
        return this.o.g();
    }

    public final k2b h(int i) {
        int i2;
        int i3 = this.b + this.c;
        if (this.p) {
            return null;
        }
        List list = this.a;
        if (list.isEmpty() || this.i == null || (i2 = this.l - i) < 0 || i2 >= i3) {
            return null;
        }
        float f = this.k - (i3 != 0 ? i / i3 : 0.0f);
        if (this.j == null || f >= 0.5f || f <= -0.5f) {
            return null;
        }
        bb9 bb9Var = (bb9) ql2.K0(list);
        bb9 bb9Var2 = (bb9) ql2.S0(list);
        int i4 = this.g;
        int i5 = this.f;
        if (i < 0) {
            if (Math.min((bb9Var.j + i3) - i5, (bb9Var2.j + i3) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - bb9Var.j, i4 - bb9Var2.j) <= i) {
            return null;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((bb9) list.get(i6)).a(i);
        }
        List list2 = this.q;
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((bb9) list2.get(i7)).a(i);
        }
        List list3 = this.r;
        int size3 = list3.size();
        for (int i8 = 0; i8 < size3; i8++) {
            ((bb9) list3.get(i8)).a(i);
        }
        return new k2b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, f, i2, this.m || i > 0, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public final long i() {
        xa9 xa9Var = this.o;
        return (((long) xa9Var.b()) << 32) | (((long) xa9Var.a()) & 4294967295L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ k2b(int i, int i2, int i3, int i4, int i5, int i6, akd akdVar, xa9 xa9Var, hc3 hc3Var, w04 w04Var, long j) {
        mp4 mp4Var = mp4.q;
        this(mp4Var, i, i2, i3, dsa.t, i4, i5, i6, null, null, 0.0f, 0, false, akdVar, xa9Var, false, mp4Var, mp4Var, hc3Var, w04Var, j);
    }
}
