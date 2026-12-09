package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n5h extends wr9 {
    public final String q;
    public final t5h t;
    public final fn5 u;
    public final pd8 v;
    public final int w;
    public final boolean x;
    public final int y;
    public final int z;

    public n5h(String str, t5h t5hVar, fn5 fn5Var, pd8 pd8Var, int i, boolean z, int i2, int i3) {
        this.q = str;
        this.t = t5hVar;
        this.u = fn5Var;
        this.v = pd8Var;
        this.w = i;
        this.x = z;
        this.y = i2;
        this.z = i3;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        r5h r5hVar = new r5h();
        r5hVar.G = this.q;
        r5hVar.H = this.t;
        r5hVar.I = this.u;
        r5hVar.J = this.v;
        r5hVar.K = this.w;
        r5hVar.L = this.x;
        r5hVar.M = this.y;
        r5hVar.N = this.z;
        return r5hVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z4;
        boolean z5;
        fn5 fn5Var;
        fn5 fn5Var2;
        pd8 pd8Var;
        pd8 pd8Var2;
        int i5;
        int i6;
        r5h r5hVar = (r5h) rr9Var;
        r5hVar.getClass();
        t5h t5hVar = r5hVar.H;
        boolean z6 = true;
        t5h t5hVar2 = this.t;
        if (t5hVar2 != t5hVar) {
            if (!t5hVar2.a.c(t5hVar.a)) {
                z = true;
            }
            str = r5hVar.G;
            str2 = this.q;
            if (e77.i(str, str2)) {
                z2 = false;
            } else {
                r5hVar.G = str2;
                r5hVar.R = null;
                z2 = true;
            }
            z3 = !r5hVar.H.d(t5hVar2);
            r5hVar.H = t5hVar2;
            i = r5hVar.N;
            i2 = this.z;
            if (i != i2) {
                r5hVar.N = i2;
                z3 = true;
            }
            i3 = r5hVar.M;
            i4 = this.y;
            if (i3 != i4) {
                r5hVar.M = i4;
                z3 = true;
            }
            z4 = r5hVar.L;
            z5 = this.x;
            if (z4 != z5) {
                r5hVar.L = z5;
                z3 = true;
            }
            fn5Var = r5hVar.I;
            fn5Var2 = this.u;
            if (!e77.i(fn5Var, fn5Var2)) {
                r5hVar.I = fn5Var2;
                z3 = true;
            }
            pd8Var = r5hVar.J;
            pd8Var2 = this.v;
            if (!e77.i(pd8Var, pd8Var2)) {
                r5hVar.J = pd8Var2;
                z3 = true;
            }
            i5 = r5hVar.K;
            i6 = this.w;
            if (i5 == i6) {
                z6 = z3;
            } else {
                r5hVar.K = i6;
            }
            if (z2 || z6) {
                r3b r3bVarT1 = r5hVar.t1();
                String str3 = r5hVar.G;
                t5h t5hVar3 = r5hVar.H;
                fn5 fn5Var3 = r5hVar.I;
                pd8 pd8Var3 = r5hVar.J;
                int i7 = r5hVar.K;
                boolean z7 = r5hVar.L;
                int i8 = r5hVar.M;
                int i9 = r5hVar.N;
                r3bVarT1.a = str3;
                r3bVarT1.b = t5hVar3;
                r3bVarT1.c = fn5Var3;
                r3bVarT1.d = pd8Var3;
                r3bVarT1.e = i7;
                r3bVarT1.f = z7;
                r3bVarT1.g = i8;
                r3bVarT1.h = i9;
                r3bVarT1.t = (r3bVarT1.t << 2) | 2;
                r3bVarT1.k = null;
                r3bVarT1.o = null;
                r3bVarT1.p = null;
                r3bVarT1.r = -1;
                r3bVarT1.s = -1;
                r3bVarT1.u = false;
                r3bVarT1.q = h63.h(0, 0, 0, 0);
                r3bVarT1.m = 0L;
                r3bVarT1.l = false;
            }
            if (r5hVar.F) {
                if (z2 || (z && r5hVar.Q != null)) {
                    leg.v0(r5hVar);
                }
                if (z2 || z6) {
                    bf3.L(r5hVar);
                    leg.u0(r5hVar);
                }
                if (z) {
                    leg.u0(r5hVar);
                }
            }
        }
        t5hVar2.getClass();
        z = false;
        str = r5hVar.G;
        str2 = this.q;
        if (e77.i(str, str2)) {
            z2 = false;
        } else {
            r5hVar.G = str2;
            r5hVar.R = null;
            z2 = true;
        }
        z3 = !r5hVar.H.d(t5hVar2);
        r5hVar.H = t5hVar2;
        i = r5hVar.N;
        i2 = this.z;
        if (i != i2) {
            r5hVar.N = i2;
            z3 = true;
        }
        i3 = r5hVar.M;
        i4 = this.y;
        if (i3 != i4) {
            r5hVar.M = i4;
            z3 = true;
        }
        z4 = r5hVar.L;
        z5 = this.x;
        if (z4 != z5) {
            r5hVar.L = z5;
            z3 = true;
        }
        fn5Var = r5hVar.I;
        fn5Var2 = this.u;
        if (!e77.i(fn5Var, fn5Var2)) {
            r5hVar.I = fn5Var2;
            z3 = true;
        }
        pd8Var = r5hVar.J;
        pd8Var2 = this.v;
        if (!e77.i(pd8Var, pd8Var2)) {
            r5hVar.J = pd8Var2;
            z3 = true;
        }
        i5 = r5hVar.K;
        i6 = this.w;
        if (i5 == i6) {
            z6 = z3;
        } else {
            r5hVar.K = i6;
        }
        if (z2) {
            r3b r3bVarT2 = r5hVar.t1();
            String str4 = r5hVar.G;
            t5h t5hVar4 = r5hVar.H;
            fn5 fn5Var4 = r5hVar.I;
            pd8 pd8Var4 = r5hVar.J;
            int i10 = r5hVar.K;
            boolean z8 = r5hVar.L;
            int i11 = r5hVar.M;
            int i12 = r5hVar.N;
            r3bVarT2.a = str4;
            r3bVarT2.b = t5hVar4;
            r3bVarT2.c = fn5Var4;
            r3bVarT2.d = pd8Var4;
            r3bVarT2.e = i10;
            r3bVarT2.f = z8;
            r3bVarT2.g = i11;
            r3bVarT2.h = i12;
            r3bVarT2.t = (r3bVarT2.t << 2) | 2;
            r3bVarT2.k = null;
            r3bVarT2.o = null;
            r3bVarT2.p = null;
            r3bVarT2.r = -1;
            r3bVarT2.s = -1;
            r3bVarT2.u = false;
            r3bVarT2.q = h63.h(0, 0, 0, 0);
            r3bVarT2.m = 0L;
            r3bVarT2.l = false;
        } else {
            r3b r3bVarT3 = r5hVar.t1();
            String str5 = r5hVar.G;
            t5h t5hVar5 = r5hVar.H;
            fn5 fn5Var5 = r5hVar.I;
            pd8 pd8Var5 = r5hVar.J;
            int i13 = r5hVar.K;
            boolean z9 = r5hVar.L;
            int i14 = r5hVar.M;
            int i15 = r5hVar.N;
            r3bVarT3.a = str5;
            r3bVarT3.b = t5hVar5;
            r3bVarT3.c = fn5Var5;
            r3bVarT3.d = pd8Var5;
            r3bVarT3.e = i13;
            r3bVarT3.f = z9;
            r3bVarT3.g = i14;
            r3bVarT3.h = i15;
            r3bVarT3.t = (r3bVarT3.t << 2) | 2;
            r3bVarT3.k = null;
            r3bVarT3.o = null;
            r3bVarT3.p = null;
            r3bVarT3.r = -1;
            r3bVarT3.s = -1;
            r3bVarT3.u = false;
            r3bVarT3.q = h63.h(0, 0, 0, 0);
            r3bVarT3.m = 0L;
            r3bVarT3.l = false;
        }
        if (r5hVar.F) {
            if (z2) {
                leg.v0(r5hVar);
            } else {
                leg.v0(r5hVar);
            }
            if (z2) {
                bf3.L(r5hVar);
                leg.u0(r5hVar);
            } else {
                bf3.L(r5hVar);
                leg.u0(r5hVar);
            }
            if (z) {
                leg.u0(r5hVar);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n5h)) {
            return false;
        }
        n5h n5hVar = (n5h) obj;
        return e77.i(this.q, n5hVar.q) && e77.i(this.t, n5hVar.t) && e77.i(this.u, n5hVar.u) && e77.i(this.v, n5hVar.v) && this.w == n5hVar.w && this.x == n5hVar.x && this.y == n5hVar.y && this.z == n5hVar.z;
    }

    public final int hashCode() {
        return (((tb2.d(bjb.b(this.w, bjb.f((this.u.hashCode() + bvc.g(this.t, this.q.hashCode() * 31, 31)) * 31, 31, this.v.q), 31), 31, this.x) + this.y) * 31) + this.z) * 31;
    }
}
