package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t5h {
    public static final t5h d = new t5h(0, 0, null, null, null, 0, 0, 0, 0, 0, null, null, 0, 16777215);
    public final f2g a;
    public final t3b b;
    public final kkb c;

    /* JADX WARN: Illegal instructions before constructor call */
    public t5h(long j, long j2, po5 po5Var, fo5 fo5Var, gn5 gn5Var, long j3, long j4, int i, int i2, long j5, kkb kkbVar, yu7 yu7Var, int i3, int i4) {
        long jE = (i4 & 1) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j;
        long jM = (i4 & 2) != 0 ? qt.M(Float.NaN, 0L) : j2;
        po5 po5Var2 = (i4 & 4) != 0 ? null : po5Var;
        fo5 fo5Var2 = (i4 & 8) != 0 ? null : fo5Var;
        gn5 gn5Var2 = (i4 & 32) != 0 ? null : gn5Var;
        long jM2 = (i4 & 128) != 0 ? qt.M(Float.NaN, 0L) : j3;
        long jE2 = (i4 & 2048) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j4;
        int i5 = (32768 & i4) != 0 ? 0 : i;
        int i6 = (65536 & i4) != 0 ? 0 : i2;
        long jM3 = (131072 & i4) != 0 ? qt.M(Float.NaN, 0L) : j5;
        kkb kkbVar2 = (524288 & i4) != 0 ? null : kkbVar;
        kkb kkbVar3 = kkbVar2;
        this(new f2g(jE, jM, po5Var2, fo5Var2, (io5) null, gn5Var2, (String) null, jM2, (ge1) null, (f4h) null, (pd8) null, jE2, (j0h) null, (wie) null, kkbVar2 != null ? kkbVar2.a : null), new t3b(i5, i6, jM3, null, kkbVar3 != null ? kkbVar3.b : null, (1048576 & i4) != 0 ? null : yu7Var, (i4 & 2097152) == 0 ? i3 : 0, 0, null), kkbVar3);
    }

    public static t5h a(t5h t5hVar, long j, long j2, po5 po5Var, gn5 gn5Var, long j3, wie wieVar, long j4, kkb kkbVar, yu7 yu7Var, int i, int i2) {
        e4h kn2Var;
        long jB = (i2 & 1) != 0 ? t5hVar.a.b.b() : j;
        long j5 = (i2 & 2) != 0 ? t5hVar.a.c : j2;
        po5 po5Var2 = (i2 & 4) != 0 ? t5hVar.a.d : po5Var;
        f2g f2gVar = t5hVar.a;
        fo5 fo5Var = f2gVar.e;
        io5 io5Var = f2gVar.f;
        gn5 gn5Var2 = (i2 & 32) != 0 ? f2gVar.g : gn5Var;
        String str = (i2 & 64) != 0 ? f2gVar.h : "tnum";
        long j6 = (i2 & 128) != 0 ? f2gVar.i : j3;
        ge1 ge1Var = f2gVar.j;
        f4h f4hVar = f2gVar.k;
        pd8 pd8Var = f2gVar.l;
        long j7 = f2gVar.m;
        j0h j0hVar = f2gVar.n;
        wie wieVar2 = (i2 & 8192) != 0 ? f2gVar.o : wieVar;
        qh4 qh4Var = f2gVar.q;
        int i3 = (i2 & 32768) != 0 ? t5hVar.b.b : 3;
        int i4 = (i2 & 65536) != 0 ? t5hVar.b.c : 1;
        long j8 = (i2 & 131072) != 0 ? t5hVar.b.d : j4;
        t3b t3bVar = t5hVar.b;
        h4h h4hVar = t3bVar.e;
        kkb kkbVar2 = (i2 & 524288) != 0 ? t5hVar.c : kkbVar;
        yu7 yu7Var2 = (i2 & 1048576) != 0 ? t3bVar.g : yu7Var;
        int i5 = (i2 & 2097152) != 0 ? t3bVar.h : i;
        int i6 = (i2 & 4194304) != 0 ? t3bVar.i : 2;
        e5h e5hVar = t3bVar.j;
        if (ili.a(jB, f2gVar.b.b())) {
            kn2Var = f2gVar.b;
        } else {
            kn2Var = jB != 16 ? new kn2(jB) : d4h.a;
        }
        return new t5h(new f2g(kn2Var, j5, po5Var2, fo5Var, io5Var, gn5Var2, str, j6, ge1Var, f4hVar, pd8Var, j7, j0hVar, wieVar2, kkbVar2 != null ? kkbVar2.a : null, qh4Var), new t3b(i3, i4, j8, h4hVar, kkbVar2 != null ? kkbVar2.b : null, yu7Var2, i5, i6, e5hVar), kkbVar2);
    }

    public static t5h f(t5h t5hVar, long j, long j2, po5 po5Var, fo5 fo5Var, long j3, j0h j0hVar, int i, long j4, int i2) {
        long jM = (i2 & 2) != 0 ? qt.M(Float.NaN, 0L) : j2;
        po5 po5Var2 = (i2 & 4) != 0 ? null : po5Var;
        fo5 fo5Var2 = (i2 & 8) != 0 ? null : fo5Var;
        long jM2 = (i2 & 128) != 0 ? qt.M(Float.NaN, 0L) : j3;
        long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
        j0h j0hVar2 = (i2 & 4096) != 0 ? null : j0hVar;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long jM3 = (i2 & 131072) != 0 ? qt.M(Float.NaN, 0L) : j4;
        f2g f2gVarA = g2g.a(t5hVar.a, j, null, Float.NaN, jM, po5Var2, fo5Var2, null, null, null, jM2, null, null, null, jE, j0hVar2, null, null, null);
        t3b t3bVarA = u3b.a(t5hVar.b, i3, 0, jM3, null, null, null, 0, 0, null);
        return (t5hVar.a == f2gVarA && t5hVar.b == t3bVarA) ? t5hVar : new t5h(f2gVarA, t3bVarA);
    }

    public final xo1 b() {
        return this.a.b.c();
    }

    public final long c() {
        return this.a.b.b();
    }

    public final boolean d(t5h t5hVar) {
        if (this != t5hVar) {
            return e77.i(this.b, t5hVar.b) && this.a.b(t5hVar.a);
        }
        return true;
    }

    public final t5h e(t5h t5hVar) {
        return (t5hVar == null || t5hVar.equals(d)) ? this : new t5h(this.a.d(t5hVar.a), this.b.a(t5hVar.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t5h)) {
            return false;
        }
        t5h t5hVar = (t5h) obj;
        return e77.i(this.a, t5hVar.a) && e77.i(this.b, t5hVar.b) && e77.i(this.c, t5hVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        kkb kkbVar = this.c;
        return iHashCode + (kkbVar != null ? kkbVar.hashCode() : 0);
    }

    public final String toString() {
        String strI = wl2.i(c());
        xo1 xo1VarB = b();
        f2g f2gVar = this.a;
        float fA = f2gVar.b.a();
        String strE = e6h.e(f2gVar.c);
        po5 po5Var = f2gVar.d;
        fo5 fo5Var = f2gVar.e;
        io5 io5Var = f2gVar.f;
        gn5 gn5Var = f2gVar.g;
        String str = f2gVar.h;
        String strE2 = e6h.e(f2gVar.i);
        ge1 ge1Var = f2gVar.j;
        f4h f4hVar = f2gVar.k;
        pd8 pd8Var = f2gVar.l;
        String strI2 = wl2.i(f2gVar.m);
        j0h j0hVar = f2gVar.n;
        wie wieVar = f2gVar.o;
        qh4 qh4Var = f2gVar.q;
        t3b t3bVar = this.b;
        String strB = xyg.b(t3bVar.b);
        String strA = n0h.a(t3bVar.c);
        String strE3 = e6h.e(t3bVar.d);
        h4h h4hVar = t3bVar.e;
        yu7 yu7Var = t3bVar.g;
        String strA2 = ku7.a(t3bVar.h);
        String strA3 = fr6.a(t3bVar.i);
        e5h e5hVar = t3bVar.j;
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append(strI);
        sb.append(", brush=");
        sb.append(xo1VarB);
        sb.append(", alpha=");
        sb.append(fA);
        sb.append(", fontSize=");
        sb.append(strE);
        sb.append(", fontWeight=");
        sb.append(po5Var);
        sb.append(", fontStyle=");
        sb.append(fo5Var);
        sb.append(", fontSynthesis=");
        sb.append(io5Var);
        sb.append(", fontFamily=");
        sb.append(gn5Var);
        sb.append(", fontFeatureSettings=");
        tb2.A(sb, str, ", letterSpacing=", strE2, ", baselineShift=");
        sb.append(ge1Var);
        sb.append(", textGeometricTransform=");
        sb.append(f4hVar);
        sb.append(", localeList=");
        sb.append(pd8Var);
        sb.append(", background=");
        sb.append(strI2);
        sb.append(", textDecoration=");
        sb.append(j0hVar);
        sb.append(", shadow=");
        sb.append(wieVar);
        sb.append(", drawStyle=");
        sb.append(qh4Var);
        sb.append(", textAlign=");
        sb.append(strB);
        sb.append(", textDirection=");
        tb2.A(sb, strA, ", lineHeight=", strE3, ", textIndent=");
        sb.append(h4hVar);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(yu7Var);
        sb.append(", lineBreak=");
        sb.append(strA2);
        sb.append(", hyphens=");
        sb.append(strA3);
        sb.append(", textMotion=");
        sb.append(e5hVar);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public t5h(f2g f2gVar, t3b t3bVar) {
        dkb dkbVar = f2gVar.p;
        pjb pjbVar = t3bVar.f;
        this(f2gVar, t3bVar, (dkbVar == null && pjbVar == null) ? null : new kkb(dkbVar, pjbVar));
    }

    public t5h(f2g f2gVar, t3b t3bVar, kkb kkbVar) {
        this.a = f2gVar;
        this.b = t3bVar;
        this.c = kkbVar;
    }
}
