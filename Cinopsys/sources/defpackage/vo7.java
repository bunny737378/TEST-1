package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class vo7 {
    public final fp7 a;
    public final z2a b;
    public final po7 c;
    public final j27 d;
    public final long e;
    public final boolean f;
    public final om7 g;
    public final int h;
    public final long i;
    public final int j;
    public final int k;
    public final int l;
    public final hc3 m;
    public final boolean n;
    public final List o;
    public final f56 p;
    public final lo7 q;
    public final uo7 r;
    public final iv s;
    public final int t;

    public vo7(fp7 fp7Var, z2a z2aVar, po7 po7Var, j27 j27Var, long j, boolean z, om7 om7Var, int i, long j2, int i2, int i3, int i4, hc3 hc3Var, boolean z2, List list, f56 f56Var, lo7 lo7Var) {
        this.a = fp7Var;
        this.b = z2aVar;
        this.c = po7Var;
        this.d = j27Var;
        this.e = j;
        this.f = z;
        this.g = om7Var;
        this.h = i;
        this.i = j2;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        this.m = hc3Var;
        this.n = z2;
        this.o = list;
        this.p = f56Var;
        this.q = lo7Var;
        this.r = new uo7(this, z, po7Var, om7Var, j27Var);
        this.s = fp7Var.t;
        this.t = ((int[]) j27Var.u).length;
    }

    public final long a(po7 po7Var, int i, int i2) {
        int i3;
        if (po7Var.b.v.C(i)) {
            i3 = this.t;
            i2 = 0;
        } else {
            i3 = 1;
        }
        return (((long) i2) << 32) | (((long) (i3 + i2)) & 4294967295L);
    }
}
