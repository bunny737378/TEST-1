package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xn7 implements pm7 {
    public final int a;
    public final List b;
    public final boolean c;
    public final pg1 d;
    public final qg1 e;
    public final eh7 f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final Object k;
    public final Object l;
    public final im7 m;
    public final long n;
    public int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public boolean v;
    public int w = Integer.MIN_VALUE;
    public int x;
    public int y;
    public final int[] z;

    public xn7(int i, List list, boolean z, pg1 pg1Var, qg1 qg1Var, eh7 eh7Var, int i2, int i3, int i4, long j, Object obj, Object obj2, im7 im7Var, long j2) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.d = pg1Var;
        this.e = qg1Var;
        this.f = eh7Var;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = j;
        this.k = obj;
        this.l = obj2;
        this.m = im7Var;
        this.n = j2;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            lib libVar = (lib) list.get(i6);
            boolean z2 = this.c;
            i5 += z2 ? libVar.t : libVar.q;
            iMax = Math.max(iMax, !z2 ? libVar.t : libVar.q);
        }
        this.p = i5;
        this.u = iMax;
        this.z = new int[this.b.size() << 1];
        if (this.c) {
            this.t = this.i;
            this.r = i5;
            this.q = iMax;
            this.s = 0;
            return;
        }
        this.t = 0;
        this.r = iMax;
        this.q = i5;
        this.s = this.i;
    }

    @Override // defpackage.pm7
    public final int a() {
        return this.s;
    }

    @Override // defpackage.pm7
    public final int b() {
        return 1;
    }

    @Override // defpackage.pm7
    public final int c() {
        return this.r;
    }

    @Override // defpackage.pm7
    public final long d() {
        return this.n;
    }

    @Override // defpackage.pm7
    public final List e() {
        return this.b;
    }

    @Override // defpackage.pm7
    public final int f() {
        return this.t;
    }

    @Override // defpackage.pm7
    public final long g(int i) {
        if (i == 0 && this.b.size() == 0) {
            int i2 = this.o;
            return this.c ? ((long) i2) & 4294967295L : ((long) i2) << 32;
        }
        int i3 = i << 1;
        int[] iArr = this.z;
        return (((long) iArr[i3]) << 32) | (((long) iArr[i3 + 1]) & 4294967295L);
    }

    @Override // defpackage.pm7
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.pm7
    public final Object getKey() {
        return this.k;
    }

    @Override // defpackage.pm7
    public final int h() {
        return 0;
    }

    @Override // defpackage.pm7
    public final int i() {
        return this.q;
    }

    @Override // defpackage.pm7
    public final void j() {
        this.v = true;
    }

    @Override // defpackage.pm7
    public final void k(int i, int i2, int i3, int i4) {
        o(i, i3, i4);
    }

    public final int l(long j) {
        return (int) (this.c ? j & 4294967295L : j >> 32);
    }

    public final int m() {
        int i;
        int i2;
        if (this.c) {
            i = this.r;
            i2 = this.t;
        } else {
            i = this.q;
            i2 = this.s;
        }
        int i3 = i + i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    public final void n(kib kibVar, boolean z) {
        j56 j56Var;
        long j;
        if (this.w == Integer.MIN_VALUE) {
            m17.a("position() should be called first");
        }
        List list = this.b;
        int size = list.size();
        int i = 0;
        while (i < size) {
            lib libVar = (lib) list.get(i);
            int i2 = this.x;
            boolean z2 = this.c;
            int i3 = i2 - (z2 ? libVar.t : libVar.q);
            int i4 = this.y;
            long jG = g(i);
            fm7 fm7VarA = this.m.a(i, this.k);
            if (fm7VarA != null) {
                if (z) {
                    fm7VarA.n = jG;
                } else {
                    if (!r47.b(fm7VarA.n, 9223372034707292159L)) {
                        jG = fm7VarA.n;
                    }
                    long jD = r47.d(jG, ((r47) fm7VarA.r.getValue()).a);
                    if ((l(jG) <= i3 && l(jD) <= i3) || (l(jG) >= i4 && l(jD) >= i4)) {
                        fm7VarA.b();
                    }
                    jG = jD;
                }
                j56Var = fm7VarA.o;
            } else {
                j56Var = null;
            }
            long jD2 = r47.d(jG, this.j);
            if (z || fm7VarA == null) {
                list = list;
                size = size;
            } else {
                if (z2 || this.f != eh7.t) {
                    j = jD2;
                } else {
                    int i5 = this.w;
                    int i6 = this.h;
                    int i7 = this.g;
                    if (z2) {
                        j = (((long) ((int) (jD2 >> 32))) << 32) | (((long) ((((i5 + i7) + i6) - ((int) (jD2 & 4294967295L))) - (z2 ? libVar.t : libVar.q))) & 4294967295L);
                    } else {
                        j = (((long) ((int) (jD2 & 4294967295L))) & 4294967295L) | (((long) ((((i5 + i7) + i6) - ((int) (jD2 >> 32))) - (z2 ? libVar.t : libVar.q))) << 32);
                    }
                }
                fm7VarA.m = j;
            }
            if (z2) {
                if (j56Var != null) {
                    kibVar.f(libVar);
                    libVar.q0(r47.d(jD2, libVar.w), 0.0f, j56Var);
                } else {
                    kib.u(kibVar, libVar, jD2);
                }
            } else if (j56Var != null) {
                kib.r(kibVar, libVar, jD2, j56Var);
            } else {
                kib.p(kibVar, libVar, jD2);
            }
            i++;
            list = list;
            size = size;
        }
    }

    public final void o(int i, int i2, int i3) {
        int i4;
        this.o = i;
        boolean z = this.c;
        this.w = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            lib libVar = (lib) list.get(i5);
            int i6 = i5 << 1;
            int[] iArr = this.z;
            if (z) {
                pg1 pg1Var = this.d;
                if (pg1Var == null) {
                    throw cg5.c("null horizontalAlignment when isVertical == true");
                }
                iArr[i6] = pg1Var.a(libVar.q, i2, this.f);
                iArr[i6 + 1] = i;
                i4 = libVar.t;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                qg1 qg1Var = this.e;
                if (qg1Var == null) {
                    throw cg5.c("null verticalAlignment when isVertical == false");
                }
                iArr[i7] = qg1Var.a(libVar.t, i3);
                i4 = libVar.q;
            }
            i += i4;
        }
        this.x = -this.g;
        this.y = this.w + this.h;
    }
}
