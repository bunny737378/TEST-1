package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class yo7 implements xa9 {
    public final int[] a;
    public final int[] b;
    public final float c;
    public final xa9 d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final j27 i;
    public final ztk j;
    public final w04 k;
    public final lo7 l;
    public final int m;
    public final List n;
    public final long o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final hc3 u;
    public final dsa v;

    public yo7(int[] iArr, int[] iArr2, float f, xa9 xa9Var, float f2, boolean z, boolean z2, boolean z3, j27 j27Var, ztk ztkVar, w04 w04Var, lo7 lo7Var, int i, List list, long j, int i2, int i3, int i4, int i5, int i6, hc3 hc3Var) {
        this.a = iArr;
        this.b = iArr2;
        this.c = f;
        this.d = xa9Var;
        this.e = f2;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = j27Var;
        this.j = ztkVar;
        this.k = w04Var;
        this.l = lo7Var;
        this.m = i;
        this.n = list;
        this.o = j;
        this.p = i2;
        this.q = i3;
        this.r = i4;
        this.s = i5;
        this.t = i6;
        this.u = hc3Var;
        this.v = z2 ? dsa.q : dsa.t;
    }

    @Override // defpackage.xa9
    public final int a() {
        return this.d.a();
    }

    @Override // defpackage.xa9
    public final int b() {
        return this.d.b();
    }

    @Override // defpackage.xa9
    public final Map c() {
        return this.d.c();
    }

    @Override // defpackage.xa9
    public final void d() {
        this.d.d();
    }

    @Override // defpackage.xa9
    public final gt5 e() {
        return this.d.e();
    }

    @Override // defpackage.xa9
    public final ut5 f() {
        return this.d.f();
    }

    @Override // defpackage.xa9
    public final gt5 g() {
        return this.d.g();
    }

    public final yo7 h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (this.h) {
            return null;
        }
        List list = this.n;
        if (list.isEmpty() || this.a.length == 0) {
            return null;
        }
        int[] iArr = this.b;
        if (iArr.length == 0) {
            return null;
        }
        int i5 = this.s;
        int i6 = this.q;
        int i7 = i6 - i5;
        int size = list.size();
        int i8 = 0;
        while (true) {
            boolean z2 = true;
            if (i8 >= size) {
                int size2 = list.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    ap7 ap7Var = (ap7) list.get(i9);
                    boolean z3 = ap7Var.d;
                    if (!ap7Var.u) {
                        long j = ap7Var.w;
                        long j2 = 4294967295L;
                        char c = ' ';
                        if (z3) {
                            i2 = (int) (j >> 32);
                            i3 = ((int) (j & 4294967295L)) + i;
                        } else {
                            i2 = ((int) (j >> 32)) + i;
                            i3 = (int) (j & 4294967295L);
                        }
                        ap7Var.w = (((long) i2) << 32) | (((long) i3) & 4294967295L);
                        if (z) {
                            int size3 = ap7Var.c.size();
                            int i10 = 0;
                            while (i10 < size3) {
                                fm7 fm7VarA = ap7Var.j.a(i10, ap7Var.b);
                                long j3 = j2;
                                if (fm7VarA != null) {
                                    long j4 = fm7VarA.l;
                                    char c2 = c;
                                    int i11 = (int) (j4 >> c2);
                                    if (z3) {
                                        i4 = ((int) (j4 & j3)) + i;
                                    } else {
                                        i11 += i;
                                        i4 = (int) (j4 & j3);
                                    }
                                    fm7VarA.l = (((long) i11) << c2) | (((long) i4) & j3);
                                }
                                i10++;
                                j2 = j3;
                                c = ' ';
                            }
                        }
                    }
                }
                int length = iArr.length;
                int[] iArr2 = new int[length];
                for (int i12 = 0; i12 < length; i12++) {
                    iArr2[i12] = iArr[i12] - i;
                }
                float f = i;
                if (!this.f && i <= 0) {
                    z2 = false;
                }
                return new yo7(this.a, iArr2, f, this.d, this.e, z2, this.g, this.h, this.i, this.j, this.k, this.l, this.m, list, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
            }
            ap7 ap7Var2 = (ap7) list.get(i8);
            if (ap7Var2.u) {
                return null;
            }
            if ((ap7Var2.m() <= 0) != (ap7Var2.m() + i <= 0)) {
                return null;
            }
            int iM = ap7Var2.m();
            int i13 = this.p;
            if (iM <= i13) {
                if (i < 0) {
                    if ((ap7Var2.n() + ap7Var2.m()) - i13 <= (-i)) {
                        return null;
                    }
                } else if (i13 - ap7Var2.m() <= i) {
                    return null;
                }
            }
            if (ap7Var2.n() + ap7Var2.m() >= i7) {
                if (i < 0) {
                    if ((ap7Var2.n() + ap7Var2.m()) - i6 <= (-i)) {
                        return null;
                    }
                } else if (i6 - ap7Var2.m() <= i) {
                    return null;
                }
            }
            i8++;
        }
    }
}
