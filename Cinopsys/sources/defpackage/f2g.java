package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f2g implements x30 {
    public final e4h b;
    public final long c;
    public final po5 d;
    public final fo5 e;
    public final io5 f;
    public final gn5 g;
    public final String h;
    public final long i;
    public final ge1 j;
    public final f4h k;
    public final pd8 l;
    public final long m;
    public final j0h n;
    public final wie o;
    public final dkb p;
    public final qh4 q;

    public f2g(long j, long j2, po5 po5Var, fo5 fo5Var, io5 io5Var, gn5 gn5Var, String str, long j3, ge1 ge1Var, f4h f4hVar, pd8 pd8Var, long j4, j0h j0hVar, wie wieVar, int i) {
        this((i & 1) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j, (i & 2) != 0 ? qt.M(Float.NaN, 0L) : j2, (i & 4) != 0 ? null : po5Var, (i & 8) != 0 ? null : fo5Var, (i & 16) != 0 ? null : io5Var, (i & 32) != 0 ? null : gn5Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? qt.M(Float.NaN, 0L) : j3, (i & 256) != 0 ? null : ge1Var, (i & 512) != 0 ? null : f4hVar, (i & 1024) != 0 ? null : pd8Var, (i & 2048) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j4, (i & 4096) != 0 ? null : j0hVar, (i & 8192) != 0 ? null : wieVar, (dkb) null);
    }

    public static f2g a(f2g f2gVar, long j, int i) {
        long jB = (i & 1) != 0 ? f2gVar.b.b() : j;
        long j2 = f2gVar.c;
        po5 po5Var = f2gVar.d;
        fo5 fo5Var = f2gVar.e;
        io5 io5Var = f2gVar.f;
        gn5 gn5Var = (i & 32) != 0 ? f2gVar.g : null;
        String str = f2gVar.h;
        long j3 = f2gVar.i;
        ge1 ge1Var = f2gVar.j;
        f4h f4hVar = f2gVar.k;
        pd8 pd8Var = f2gVar.l;
        long j4 = f2gVar.m;
        j0h j0hVar = f2gVar.n;
        wie wieVar = f2gVar.o;
        dkb dkbVar = f2gVar.p;
        qh4 qh4Var = f2gVar.q;
        e4h kn2Var = f2gVar.b;
        if (!ili.a(jB, kn2Var.b())) {
            kn2Var = jB != 16 ? new kn2(jB) : d4h.a;
        }
        return new f2g(kn2Var, j2, po5Var, fo5Var, io5Var, gn5Var, str, j3, ge1Var, f4hVar, pd8Var, j4, j0hVar, wieVar, dkbVar, qh4Var);
    }

    public final boolean b(f2g f2gVar) {
        if (this != f2gVar) {
            return e6h.a(this.c, f2gVar.c) && e77.i(this.d, f2gVar.d) && e77.i(this.e, f2gVar.e) && e77.i(this.f, f2gVar.f) && e77.i(this.g, f2gVar.g) && e77.i(this.h, f2gVar.h) && e6h.a(this.i, f2gVar.i) && e77.i(this.j, f2gVar.j) && e77.i(this.k, f2gVar.k) && e77.i(this.l, f2gVar.l) && ili.a(this.m, f2gVar.m) && e77.i(this.p, f2gVar.p);
        }
        return true;
    }

    public final boolean c(f2g f2gVar) {
        return e77.i(this.b, f2gVar.b) && e77.i(this.n, f2gVar.n) && e77.i(this.o, f2gVar.o) && e77.i(this.q, f2gVar.q);
    }

    public final f2g d(f2g f2gVar) {
        if (f2gVar == null) {
            return this;
        }
        e4h e4hVar = f2gVar.b;
        return g2g.a(this, e4hVar.b(), e4hVar.c(), e4hVar.a(), f2gVar.c, f2gVar.d, f2gVar.e, f2gVar.f, f2gVar.g, f2gVar.h, f2gVar.i, f2gVar.j, f2gVar.k, f2gVar.l, f2gVar.m, f2gVar.n, f2gVar.o, f2gVar.p, f2gVar.q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2g)) {
            return false;
        }
        f2g f2gVar = (f2g) obj;
        return b(f2gVar) && c(f2gVar);
    }

    public final int hashCode() {
        e4h e4hVar = this.b;
        int iHashCode = Long.hashCode(e4hVar.b()) * 31;
        xo1 xo1VarC = e4hVar.c();
        int iD = bjb.d((Float.hashCode(e4hVar.a()) + ((iHashCode + (xo1VarC != null ? xo1VarC.hashCode() : 0)) * 31)) * 31, 31, this.c);
        po5 po5Var = this.d;
        int i = (iD + (po5Var != null ? po5Var.q : 0)) * 31;
        fo5 fo5Var = this.e;
        int iHashCode2 = (i + (fo5Var != null ? Integer.hashCode(fo5Var.a) : 0)) * 31;
        io5 io5Var = this.f;
        int iHashCode3 = (iHashCode2 + (io5Var != null ? Integer.hashCode(io5Var.a) : 0)) * 31;
        gn5 gn5Var = this.g;
        int iHashCode4 = (iHashCode3 + (gn5Var != null ? gn5Var.hashCode() : 0)) * 31;
        String str = this.h;
        int iD2 = bjb.d((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31, 31, this.i);
        ge1 ge1Var = this.j;
        int iHashCode5 = (iD2 + (ge1Var != null ? Float.hashCode(ge1Var.a) : 0)) * 31;
        f4h f4hVar = this.k;
        int iHashCode6 = (iHashCode5 + (f4hVar != null ? f4hVar.hashCode() : 0)) * 31;
        pd8 pd8Var = this.l;
        int iD3 = bjb.d((iHashCode6 + (pd8Var != null ? pd8Var.q.hashCode() : 0)) * 31, 31, this.m);
        j0h j0hVar = this.n;
        int i2 = (iD3 + (j0hVar != null ? j0hVar.a : 0)) * 31;
        wie wieVar = this.o;
        int iHashCode7 = (i2 + (wieVar != null ? wieVar.hashCode() : 0)) * 31;
        dkb dkbVar = this.p;
        int iHashCode8 = (iHashCode7 + (dkbVar != null ? dkbVar.hashCode() : 0)) * 31;
        qh4 qh4Var = this.q;
        return iHashCode8 + (qh4Var != null ? qh4Var.hashCode() : 0);
    }

    public final String toString() {
        e4h e4hVar = this.b;
        String strI = wl2.i(e4hVar.b());
        xo1 xo1VarC = e4hVar.c();
        float fA = e4hVar.a();
        String strE = e6h.e(this.c);
        String strE2 = e6h.e(this.i);
        String strI2 = wl2.i(this.m);
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        sb.append(strI);
        sb.append(", brush=");
        sb.append(xo1VarC);
        sb.append(", alpha=");
        sb.append(fA);
        sb.append(", fontSize=");
        sb.append(strE);
        sb.append(", fontWeight=");
        sb.append(this.d);
        sb.append(", fontStyle=");
        sb.append(this.e);
        sb.append(", fontSynthesis=");
        sb.append(this.f);
        sb.append(", fontFamily=");
        sb.append(this.g);
        sb.append(", fontFeatureSettings=");
        tb2.A(sb, this.h, ", letterSpacing=", strE2, ", baselineShift=");
        sb.append(this.j);
        sb.append(", textGeometricTransform=");
        sb.append(this.k);
        sb.append(", localeList=");
        sb.append(this.l);
        sb.append(", background=");
        sb.append(strI2);
        sb.append(", textDecoration=");
        sb.append(this.n);
        sb.append(", shadow=");
        sb.append(this.o);
        sb.append(", platformStyle=");
        sb.append(this.p);
        sb.append(", drawStyle=");
        sb.append(this.q);
        sb.append(")");
        return sb.toString();
    }

    public f2g(long j, long j2, po5 po5Var, fo5 fo5Var, io5 io5Var, gn5 gn5Var, String str, long j3, ge1 ge1Var, f4h f4hVar, pd8 pd8Var, long j4, j0h j0hVar, wie wieVar, dkb dkbVar) {
        e4h kn2Var;
        if (j != 16) {
            kn2Var = new kn2(j);
        } else {
            kn2Var = d4h.a;
        }
        this(kn2Var, j2, po5Var, fo5Var, io5Var, gn5Var, str, j3, ge1Var, f4hVar, pd8Var, j4, j0hVar, wieVar, dkbVar, null);
    }

    public f2g(e4h e4hVar, long j, po5 po5Var, fo5 fo5Var, io5 io5Var, gn5 gn5Var, String str, long j2, ge1 ge1Var, f4h f4hVar, pd8 pd8Var, long j3, j0h j0hVar, wie wieVar, dkb dkbVar, qh4 qh4Var) {
        this.b = e4hVar;
        this.c = j;
        this.d = po5Var;
        this.e = fo5Var;
        this.f = io5Var;
        this.g = gn5Var;
        this.h = str;
        this.i = j2;
        this.j = ge1Var;
        this.k = f4hVar;
        this.l = pd8Var;
        this.m = j3;
        this.n = j0hVar;
        this.o = wieVar;
        this.p = dkbVar;
        this.q = qh4Var;
    }
}
