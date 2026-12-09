package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xk7 implements xa9 {
    public final zk7 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final xa9 e;
    public final float f;
    public final boolean g;
    public final hc3 h;
    public final w04 i;
    public final int j;
    public final gt5 k;
    public final gt5 l;
    public final int m;
    public final ym7 n;
    public final cl7 o;
    public final List p;
    public final int q;
    public final int r;
    public final int s;
    public final dsa t;
    public final int u;
    public final int v;

    public xk7(zk7 zk7Var, int i, boolean z, float f, xa9 xa9Var, float f2, boolean z2, hc3 hc3Var, w04 w04Var, int i2, gt5 gt5Var, gt5 gt5Var2, int i3, ym7 ym7Var, cl7 cl7Var, List list, int i4, int i5, int i6, dsa dsaVar, int i7, int i8) {
        this.a = zk7Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = xa9Var;
        this.f = f2;
        this.g = z2;
        this.h = hc3Var;
        this.i = w04Var;
        this.j = i2;
        this.k = gt5Var;
        this.l = gt5Var2;
        this.m = i3;
        this.n = ym7Var;
        this.o = cl7Var;
        this.p = list;
        this.q = i4;
        this.r = i5;
        this.s = i6;
        this.t = dsaVar;
        this.u = i7;
        this.v = i8;
    }

    @Override // defpackage.xa9
    public final int a() {
        return this.e.a();
    }

    @Override // defpackage.xa9
    public final int b() {
        return this.e.b();
    }

    @Override // defpackage.xa9
    public final Map c() {
        return this.e.c();
    }

    @Override // defpackage.xa9
    public final void d() {
        this.e.d();
    }

    @Override // defpackage.xa9
    public final gt5 e() {
        return this.e.e();
    }

    @Override // defpackage.xa9
    public final ut5 f() {
        return this.e.f();
    }

    @Override // defpackage.xa9
    public final gt5 g() {
        return this.e.g();
    }

    public final xk7 h(int i, boolean z) {
        zk7 zk7Var;
        List list;
        int i2;
        long j;
        if (this.g) {
            return null;
        }
        List list2 = this.p;
        if (list2.isEmpty() || (zk7Var = this.a) == null) {
            return null;
        }
        int i3 = zk7Var.g;
        int i4 = this.b - i;
        if (i4 < 0 || i4 >= i3) {
            return null;
        }
        yk7 yk7Var = (yk7) ql2.K0(list2);
        yk7 yk7Var2 = (yk7) ql2.S0(list2);
        if (yk7Var.z || yk7Var2.z) {
            return null;
        }
        int i5 = this.r;
        int i6 = this.q;
        dsa dsaVar = this.t;
        if (i < 0) {
            if (Math.min((yk7Var.l() + uh7.V(yk7Var, dsaVar)) - i6, (yk7Var2.l() + uh7.V(yk7Var2, dsaVar)) - i5) <= (-i)) {
                return null;
            }
        } else if (Math.min(i6 - uh7.V(yk7Var, dsaVar), i5 - uh7.V(yk7Var2, dsaVar)) <= i) {
            return null;
        }
        int size = list2.size();
        int i7 = 0;
        while (i7 < size) {
            yk7 yk7Var3 = (yk7) list2.get(i7);
            yk7Var3.getClass();
            if (yk7Var3.z) {
                list = list2;
                i2 = size;
            } else {
                long j2 = yk7Var3.w;
                long j3 = 4294967295L;
                yk7Var3.w = (((long) ((int) (j2 >> 32))) << 32) | (((long) (((int) (j2 & 4294967295L)) + i)) & 4294967295L);
                if (z) {
                    int size2 = yk7Var3.g.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        fm7 fm7VarA = yk7Var3.j.a(i8, yk7Var3.b);
                        if (fm7VarA != null) {
                            long j4 = fm7VarA.l;
                            j = j3;
                            fm7VarA.l = (((long) ((int) (j4 >> 32))) << 32) | (((long) (((int) (j4 & j)) + i)) & j);
                        } else {
                            j = j3;
                        }
                        i8++;
                        size = size;
                        j3 = j;
                        list2 = list2;
                    }
                }
                list = list2;
                i2 = size;
            }
            i7++;
            i4 = i4;
            size = i2;
            list2 = list;
        }
        return new xk7(this.a, i4, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, list2, this.q, this.r, this.s, dsaVar, this.u, this.v);
    }

    public final long i() {
        xa9 xa9Var = this.e;
        return (((long) xa9Var.b()) << 32) | (((long) xa9Var.a()) & 4294967295L);
    }
}
