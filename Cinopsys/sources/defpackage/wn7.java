package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class wn7 implements xa9 {
    public final xn7 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final xa9 e;
    public final float f;
    public final boolean g;
    public final hc3 h;
    public final w04 i;
    public final long j;
    public final int k;
    public final ym7 l;
    public final jn7 m;
    public final List n;
    public final int o;
    public final int p;
    public final int q;
    public final dsa r;
    public final int s;
    public final int t;

    public wn7(xn7 xn7Var, int i, boolean z, float f, xa9 xa9Var, float f2, boolean z2, hc3 hc3Var, w04 w04Var, long j, int i2, ym7 ym7Var, jn7 jn7Var, List list, int i3, int i4, int i5, dsa dsaVar, int i6, int i7) {
        this.a = xn7Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = xa9Var;
        this.f = f2;
        this.g = z2;
        this.h = hc3Var;
        this.i = w04Var;
        this.j = j;
        this.k = i2;
        this.l = ym7Var;
        this.m = jn7Var;
        this.n = list;
        this.o = i3;
        this.p = i4;
        this.q = i5;
        this.r = dsaVar;
        this.s = i6;
        this.t = i7;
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

    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    public final wn7 h(int i, boolean z) {
        xn7 xn7Var;
        int i2;
        if (this.g) {
            return null;
        }
        List list = this.n;
        if (list.isEmpty() || (xn7Var = this.a) == null) {
            return null;
        }
        int iM = xn7Var.m();
        int i3 = this.b - i;
        if (i3 < 0 || i3 >= iM) {
            return null;
        }
        xn7 xn7Var2 = (xn7) ql2.K0(list);
        xn7 xn7Var3 = (xn7) ql2.S0(list);
        if (xn7Var2.v || xn7Var3.v) {
            return null;
        }
        int i4 = xn7Var2.o;
        int i5 = this.p;
        int i6 = this.o;
        if (i < 0) {
            if (Math.min((xn7Var2.m() + i4) - i6, (xn7Var3.m() + xn7Var3.o) - i5) <= (-i)) {
                return null;
            }
        } else if (Math.min(i6 - i4, i5 - xn7Var3.o) <= i) {
            return null;
        }
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            xn7 xn7Var4 = (xn7) list.get(i7);
            boolean z2 = xn7Var4.c;
            int[] iArr = xn7Var4.z;
            if (!xn7Var4.v) {
                xn7Var4.o += i;
                int length = iArr.length;
                for (int i8 = 0; i8 < length; i8++) {
                    int i9 = i8 & 1;
                    if (z2) {
                        if (i9 != 0) {
                            iArr[i8] = iArr[i8] + i;
                        }
                    } else if (i9 == 0) {
                        iArr[i8] = iArr[i8] + i;
                    }
                }
                if (z) {
                    int size2 = xn7Var4.b.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        fm7 fm7VarA = xn7Var4.m.a(i10, xn7Var4.k);
                        if (fm7VarA != null) {
                            long j = fm7VarA.l;
                            int i11 = (int) (j >> 32);
                            if (z2) {
                                i2 = ((int) (j & 4294967295L)) + i;
                            } else {
                                i11 += i;
                                i2 = (int) (j & 4294967295L);
                            }
                            fm7VarA.l = (((long) i11) << 32) | (((long) i2) & 4294967295L);
                        }
                        i10++;
                        i3 = i3;
                    }
                }
            }
            i7++;
            i3 = i3;
        }
        return new wn7(this.a, i3, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, list, this.o, this.p, this.q, this.r, this.s, this.t);
    }

    public final long i() {
        xa9 xa9Var = this.e;
        return (((long) xa9Var.b()) << 32) | (((long) xa9Var.a()) & 4294967295L);
    }
}
