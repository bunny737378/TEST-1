package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s1a {
    public b40 a;
    public fn5 b;
    public pd8 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public List h;
    public io0 i;
    public jm9 j;
    public w04 l;
    public t5h m;
    public bm2 n;
    public eh7 o;
    public u4h p;
    public r1a s;
    public long t;
    public boolean u;
    public long k = i53.o(Float.NaN, Float.NaN);
    public int q = -1;
    public int r = -1;

    public s1a(b40 b40Var, t5h t5hVar, fn5 fn5Var, pd8 pd8Var, int i, boolean z, int i2, int i3, List list, io0 io0Var) {
        this.a = b40Var;
        this.b = fn5Var;
        this.c = pd8Var;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = list;
        this.i = io0Var;
        this.m = t5hVar;
    }

    public final int a(int i, eh7 eh7Var) {
        bm2 bm2Var;
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1 && eh7Var == this.o && ((bm2Var = this.n) == null || !bm2Var.h())) {
            return i3;
        }
        long jA = h63.a(0, i, 0, Integer.MAX_VALUE);
        if (this.g > 1) {
            jA = i(jA, eh7Var);
        }
        int iA = ick.A(b(jA, eh7Var).e);
        int i4 = g63.i(jA);
        if (iA < i4) {
            iA = i4;
        }
        this.q = i;
        this.r = iA;
        return iA;
    }

    public final q1a b(long j, eh7 eh7Var) {
        bm2 bm2VarE = e(eh7Var);
        long jV = bv3.v(j, this.e, this.d, bm2VarE.i());
        boolean z = this.e;
        int i = this.d;
        int i2 = this.f;
        return new q1a(bm2VarE, jV, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    public final boolean c(long j, eh7 eh7Var) {
        this.t = (this.t << 2) | 3;
        long jI = this.g > 1 ? i(j, eh7Var) : j;
        u4h u4hVar = this.p;
        if (u4hVar != null) {
            q1a q1aVar = u4hVar.b;
            t4h t4hVar = u4hVar.a;
            if (!this.u && !q1aVar.a.h()) {
                eh7 eh7Var2 = t4hVar.h;
                long j2 = t4hVar.k;
                if (eh7Var == eh7Var2 && (g63.b(jI, j2) || (g63.h(jI) == g63.h(j2) && g63.j(jI) == g63.j(j2) && g63.g(jI) >= q1aVar.e && !q1aVar.c))) {
                    u4h u4hVar2 = this.p;
                    u4hVar2.getClass();
                    if (g63.b(jI, u4hVar2.a.k)) {
                        return false;
                    }
                    u4h u4hVar3 = this.p;
                    u4hVar3.getClass();
                    this.p = g(eh7Var, jI, u4hVar3.b);
                    return true;
                }
            }
        }
        io0 io0Var = this.i;
        if (io0Var != null) {
            this.o = eh7Var;
            long j3 = this.m.a.c;
            r1a r1aVar = this.s;
            if (r1aVar == null) {
                r1aVar = new r1a(this);
                this.s = r1aVar;
            }
            long jB = io0Var.b(r1aVar, j, this.a);
            if (e6h.d(jB)) {
                jB = yg7.a0(j3, jB);
            }
            long j4 = jB;
            r1a r1aVar2 = this.s;
            if (r1aVar2 == null) {
                r1aVar2 = new r1a(this);
                this.s = r1aVar2;
            }
            u4h u4hVarA = r1aVar2.a();
            if (u4hVarA != null) {
                t4h t4hVar2 = u4hVarA.a;
                if (e6h.a(j4, t4hVar2.b.a.c) && t4hVar2.f == this.d) {
                    this.p = u4hVarA;
                    return true;
                }
            }
            f(t5h.a(this.m, 0L, j4, null, null, 0L, null, 0L, null, null, 0, 16777213));
        }
        this.p = g(eh7Var, jI, b(jI, eh7Var));
        this.u = false;
        return true;
    }

    public final void d(w04 w04Var) {
        w04 w04Var2 = this.l;
        long jO = w04Var != null ? i53.o(w04Var.b(), w04Var.r0()) : i53.o(Float.NaN, Float.NaN);
        if (w04Var2 == null) {
            this.l = w04Var;
            this.k = jO;
            return;
        }
        if (w04Var == null || this.k != jO) {
            this.l = w04Var;
            this.k = jO;
            this.t = (this.t << 2) | 1;
            this.n = null;
            this.p = null;
            this.r = -1;
            this.q = -1;
            this.u = false;
            this.s = null;
        }
    }

    public final bm2 e(eh7 eh7Var) {
        bm2 bm2Var = this.n;
        if (bm2Var == null || eh7Var != this.o || bm2Var.h()) {
            if (bm2Var != null && bm2Var.h()) {
                this.u = true;
            }
            this.o = eh7Var;
            this.q = -1;
            this.r = -1;
            this.j = null;
            b40 b40Var = this.a;
            t5h t5hVarH0 = qgl.h0(this.m, eh7Var);
            w04 w04Var = this.l;
            w04Var.getClass();
            fn5 fn5Var = this.b;
            pd8 pd8Var = this.c;
            List list = this.h;
            if (list == null) {
                list = mp4.q;
            }
            bm2Var = new bm2(b40Var, t5hVarH0, list, w04Var, fn5Var, this.e, pd8Var);
        }
        this.n = bm2Var;
        return bm2Var;
    }

    public final void f(t5h t5hVar) {
        boolean zD = t5hVar.d(this.m);
        this.m = t5hVar;
        if (zD) {
            return;
        }
        this.t <<= 2;
        this.n = null;
        this.p = null;
        this.r = -1;
        this.q = -1;
        this.u = false;
    }

    public final u4h g(eh7 eh7Var, long j, q1a q1aVar) {
        float fMin = Math.min(q1aVar.a.i(), q1aVar.d);
        b40 b40Var = this.a;
        t5h t5hVar = this.m;
        List list = this.h;
        if (list == null) {
            list = mp4.q;
        }
        int i = this.f;
        boolean z = this.e;
        int i2 = this.d;
        w04 w04Var = this.l;
        w04Var.getClass();
        return new u4h(new t4h(b40Var, t5hVar, list, i, z, i2, w04Var, eh7Var, this.b, this.c, j), q1aVar, h63.d(j, (((long) ick.A(fMin)) << 32) | (((long) ick.A(q1aVar.e)) & 4294967295L)));
    }

    public final void h(b40 b40Var, t5h t5hVar, fn5 fn5Var, pd8 pd8Var, int i, boolean z, int i2, int i3, List list, io0 io0Var) {
        this.a = b40Var;
        f(t5hVar);
        this.b = fn5Var;
        this.c = pd8Var;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = list;
        this.i = io0Var;
        this.t = (this.t << 2) | 2;
        this.n = null;
        this.p = null;
        this.r = -1;
        this.q = -1;
        this.u = false;
        this.s = null;
    }

    public final long i(long j, eh7 eh7Var) {
        jm9 jm9Var = this.j;
        t5h t5hVar = this.m;
        w04 w04Var = this.l;
        w04Var.getClass();
        jm9 jm9VarN0 = xg7.n0(jm9Var, eh7Var, t5hVar, w04Var, this.b, this.c);
        this.j = jm9VarN0;
        return jm9VarN0.a(this.g, j);
    }

    public final String toString() {
        String str = this.p != null ? "<TextLayoutResult>" : "null";
        String strS = i53.S(this.k);
        long j = this.t;
        u4h u4hVar = this.p;
        Object g63Var = u4hVar != null ? new g63(u4hVar.a.k) : "null";
        StringBuilder sbT = tb2.t("MultiParagraphLayoutCache(textLayoutResult=", str, ", lastDensity=", strS, ", history=");
        sbT.append(j);
        sbT.append(", constraints=");
        sbT.append(g63Var);
        sbT.append(")");
        return sbT.toString();
    }
}
