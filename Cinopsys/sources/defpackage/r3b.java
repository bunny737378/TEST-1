package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r3b {
    public String a;
    public t5h b;
    public fn5 c;
    public pd8 d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public ab9 j;
    public zv k;
    public boolean l;
    public jm9 n;
    public dw o;
    public eh7 p;
    public long t;
    public boolean u;
    public long i = i53.o(Float.NaN, Float.NaN);
    public long m = 0;
    public long q = h63.h(0, 0, 0, 0);
    public int r = -1;
    public int s = -1;

    public r3b(String str, t5h t5hVar, fn5 fn5Var, pd8 pd8Var, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = t5hVar;
        this.c = fn5Var;
        this.d = pd8Var;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = i3;
    }

    public static long e(r3b r3bVar, long j, eh7 eh7Var) {
        t5h t5hVar = r3bVar.b;
        jm9 jm9Var = r3bVar.n;
        ab9 ab9Var = r3bVar.j;
        ab9Var.getClass();
        jm9 jm9VarN0 = xg7.n0(jm9Var, eh7Var, t5hVar, ab9Var, r3bVar.c, r3bVar.d);
        r3bVar.n = jm9VarN0;
        return jm9VarN0.a(r3bVar.h, j);
    }

    public final int a(int i, eh7 eh7Var) {
        dw dwVar;
        int i2 = this.r;
        int i3 = this.s;
        if (i == i2 && i2 != -1 && eh7Var == this.p && ((dwVar = this.o) == null || !dwVar.a())) {
            return i3;
        }
        long jA = h63.a(0, i, 0, Integer.MAX_VALUE);
        if (this.h > 1) {
            jA = e(this, jA, eh7Var);
        }
        dw dwVar2 = (dw) d(eh7Var);
        long jV = bv3.v(jA, this.f, this.e, dwVar2.C.c());
        boolean z = this.f;
        int i4 = this.e;
        int i5 = this.g;
        int iA = ick.A(new zv(dwVar2, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, jV).f);
        int i6 = g63.i(jA);
        if (iA < i6) {
            iA = i6;
        }
        this.r = i;
        this.s = iA;
        return iA;
    }

    public final boolean b(long j, eh7 eh7Var) {
        dw dwVar;
        this.t = (this.t << 2) | 3;
        boolean z = true;
        long jE = this.h > 1 ? e(this, j, eh7Var) : j;
        zv zvVar = this.k;
        boolean z2 = false;
        if (zvVar != null && (dwVar = this.o) != null && !this.u && !dwVar.a() && eh7Var == this.p && (g63.b(jE, this.q) || (g63.h(jE) == g63.h(this.q) && g63.j(jE) == g63.j(this.q) && g63.g(jE) >= zvVar.f && !zvVar.d.d))) {
            if (!g63.b(jE, this.q)) {
                zv zvVar2 = this.k;
                zvVar2.getClass();
                long jD = h63.d(jE, (((long) ick.A(Math.min(zvVar2.a.C.c(), zvVar2.h()))) << 32) | (((long) ick.A(zvVar2.f)) & 4294967295L));
                this.m = jD;
                if (this.e == 3 || (((int) (jD >> 32)) >= zvVar2.h() && ((int) (jD & 4294967295L)) >= zvVar2.f)) {
                    z = false;
                }
                this.l = z;
                this.q = jE;
            }
            return false;
        }
        dw dwVar2 = (dw) d(eh7Var);
        long jV = bv3.v(jE, this.f, this.e, dwVar2.C.c());
        boolean z3 = this.f;
        int i = this.e;
        int i2 = this.g;
        zv zvVar3 = new zv(dwVar2, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, jV);
        this.u = false;
        this.q = jE;
        int iA = ick.A(zvVar3.h());
        float f = zvVar3.f;
        long jD2 = h63.d(jE, (((long) iA) << 32) | (((long) ick.A(f)) & 4294967295L));
        this.m = jD2;
        if (this.e != 3 && (((int) (jD2 >> 32)) < zvVar3.h() || ((int) (jD2 & 4294967295L)) < f)) {
            z2 = true;
        }
        this.l = z2;
        this.k = zvVar3;
        return true;
    }

    public final void c(ab9 ab9Var) {
        ab9 ab9Var2 = this.j;
        long jO = ab9Var != null ? i53.o(ab9Var.b(), ab9Var.r0()) : i53.o(Float.NaN, Float.NaN);
        if (ab9Var2 == null) {
            this.j = ab9Var;
            this.i = jO;
            return;
        }
        if (ab9Var == null || this.i != jO) {
            this.j = ab9Var;
            this.i = jO;
            this.t = (this.t << 2) | 1;
            this.k = null;
            this.o = null;
            this.p = null;
            this.r = -1;
            this.s = -1;
            this.u = false;
            this.q = h63.h(0, 0, 0, 0);
            this.m = 0L;
            this.l = false;
        }
    }

    public final q3b d(eh7 eh7Var) {
        dw dwVar = this.o;
        if (dwVar == null || eh7Var != this.p || dwVar.a()) {
            if (dwVar != null && dwVar.a()) {
                this.u = true;
            }
            this.p = eh7Var;
            this.r = -1;
            this.s = -1;
            this.n = null;
            String str = this.a;
            t5h t5hVarH0 = qgl.h0(this.b, eh7Var);
            ab9 ab9Var = this.j;
            ab9Var.getClass();
            fn5 fn5Var = this.c;
            pd8 pd8Var = this.d;
            boolean z = this.f;
            mp4 mp4Var = mp4.q;
            dwVar = new dw(str, t5hVarH0, mp4Var, mp4Var, fn5Var, pd8Var, ab9Var, z);
        }
        this.o = dwVar;
        return dwVar;
    }

    public final String toString() {
        return cg5.q(tb2.t("ParagraphLayoutCache(paragraph=", this.k != null ? "<paragraph>" : "null", ", lastDensity=", i53.S(this.i), ", history="), this.t, ", constraints=$)");
    }
}
