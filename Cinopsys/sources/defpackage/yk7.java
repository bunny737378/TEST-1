package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yk7 implements pm7 {
    public final int a;
    public final Object b;
    public final int c;
    public final eh7 d;
    public final int e;
    public final int f;
    public final List g;
    public final long h;
    public final Object i;
    public final im7 j;
    public final long k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public int s = Integer.MIN_VALUE;
    public int t;
    public int u;
    public final long v;
    public long w;
    public int x;
    public int y;
    public boolean z;

    public yk7(int i, Object obj, int i2, int i3, eh7 eh7Var, int i4, int i5, List list, long j, Object obj2, im7 im7Var, long j2, int i6, int i7) {
        this.a = i;
        this.b = obj;
        this.c = i2;
        this.d = eh7Var;
        this.e = i4;
        this.f = i5;
        this.g = list;
        this.h = j;
        this.i = obj2;
        this.j = im7Var;
        this.k = j2;
        this.l = i6;
        this.m = i7;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iMax = Math.max(iMax, ((lib) list.get(i8)).t);
        }
        this.n = iMax;
        this.r = i3;
        this.p = iMax;
        int i9 = this.c;
        this.o = i9;
        this.q = 0;
        this.v = (((long) i9) << 32) | (((long) iMax) & 4294967295L);
        this.w = 0L;
        this.x = -1;
        this.y = -1;
    }

    @Override // defpackage.pm7
    public final int a() {
        return this.q;
    }

    @Override // defpackage.pm7
    public final int b() {
        return this.m;
    }

    @Override // defpackage.pm7
    public final int c() {
        return this.p;
    }

    @Override // defpackage.pm7
    public final long d() {
        return this.k;
    }

    @Override // defpackage.pm7
    public final List e() {
        return this.g;
    }

    @Override // defpackage.pm7
    public final int f() {
        return this.r;
    }

    @Override // defpackage.pm7
    public final long g(int i) {
        return this.w;
    }

    @Override // defpackage.pm7
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.pm7
    public final Object getKey() {
        return this.b;
    }

    @Override // defpackage.pm7
    public final int h() {
        return this.l;
    }

    @Override // defpackage.pm7
    public final int i() {
        return this.o;
    }

    @Override // defpackage.pm7
    public final void j() {
        this.z = true;
    }

    @Override // defpackage.pm7
    public final void k(int i, int i2, int i3, int i4) {
        n(i, i2, i3, i4, -1, -1);
    }

    public final int l() {
        return this.p + this.r;
    }

    public final void m(kib kibVar, boolean z) {
        j56 j56Var;
        if (this.s == Integer.MIN_VALUE) {
            m17.a("position() should be called first");
        }
        List list = this.g;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            lib libVar = (lib) list.get(i);
            int i2 = this.t - libVar.t;
            int i3 = this.u;
            long j = this.w;
            fm7 fm7VarA = this.j.a(i, this.b);
            if (fm7VarA != null) {
                if (z) {
                    fm7VarA.n = j;
                } else {
                    long jD = r47.d(!r47.b(fm7VarA.n, 9223372034707292159L) ? fm7VarA.n : j, ((r47) fm7VarA.r.getValue()).a);
                    int i4 = (int) (j & 4294967295L);
                    if ((i4 <= i2 && ((int) (jD & 4294967295L)) <= i2) || (i4 >= i3 && ((int) (jD & 4294967295L)) >= i3)) {
                        fm7VarA.b();
                    }
                    j = jD;
                }
                j56Var = fm7VarA.o;
            } else {
                j56Var = null;
            }
            long jD2 = r47.d(j, this.h);
            if (!z && fm7VarA != null) {
                fm7VarA.m = jD2;
            }
            if (j56Var != null) {
                kibVar.f(libVar);
                libVar.q0(r47.d(jD2, libVar.w), 0.0f, j56Var);
            } else {
                kib.u(kibVar, libVar, jD2);
            }
        }
    }

    public final void n(int i, int i2, int i3, int i4, int i5, int i6) {
        this.s = i4;
        if (this.d == eh7.t) {
            i2 = (i3 - i2) - this.c;
        }
        this.w = (((long) i2) << 32) | (((long) i) & 4294967295L);
        this.x = i5;
        this.y = i6;
        this.t = -this.e;
        this.u = i4 + this.f;
    }
}
