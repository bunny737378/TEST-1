package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class k35 {
    public final long a;
    public final uad b;
    public final ew c;
    public final float d;
    public final float e;
    public final xo1 f;
    public final float g;
    public final xo1 h;
    public final float i;
    public final xo1 j;
    public final gdg k;
    public final float l;
    public final xo1 m;
    public final jz5 n;
    public final float o;
    public final xo1 p;

    public k35(long j, uad uadVar, ew ewVar, float f, float f2, xo1 xo1Var, float f3, xo1 xo1Var2, float f4, xo1 xo1Var3, gdg gdgVar, float f5, xo1 xo1Var4, jz5 jz5Var, float f6, xo1 xo1Var5) {
        this.a = j;
        this.b = uadVar;
        this.c = ewVar;
        this.d = f;
        this.e = f2;
        this.f = xo1Var;
        this.g = f3;
        this.h = xo1Var2;
        this.i = f4;
        this.j = xo1Var3;
        this.k = gdgVar;
        this.l = f5;
        this.m = xo1Var4;
        this.n = jz5Var;
        this.o = f6;
        this.p = xo1Var5;
    }

    public final float a() {
        return this.g;
    }

    public final xo1 b() {
        return this.h;
    }

    public final float c() {
        return this.i;
    }

    public final xo1 d() {
        return this.j;
    }

    public final float e() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k35)) {
            return false;
        }
        k35 k35Var = (k35) obj;
        return ysf.a(this.a, k35Var.a) && this.b.equals(k35Var.b) && e77.i(this.c, k35Var.c) && Float.compare(this.d, k35Var.d) == 0 && Float.compare(this.e, k35Var.e) == 0 && e77.i(this.f, k35Var.f) && Float.compare(this.g, k35Var.g) == 0 && e77.i(this.h, k35Var.h) && Float.compare(this.i, k35Var.i) == 0 && e77.i(this.j, k35Var.j) && e77.i(this.k, k35Var.k) && Float.compare(this.l, k35Var.l) == 0 && e77.i(this.m, k35Var.m) && this.n.equals(k35Var.n) && Float.compare(this.o, k35Var.o) == 0 && e77.i(this.p, k35Var.p);
    }

    public final xo1 f() {
        return this.m;
    }

    public final gdg g() {
        return this.k;
    }

    public final float h() {
        return this.d;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        ew ewVar = this.c;
        int iB = fk2.b(this.e, fk2.b(this.d, (iHashCode + (ewVar == null ? 0 : ewVar.hashCode())) * 961, 31), 31);
        xo1 xo1Var = this.f;
        int iB2 = fk2.b(this.g, (iB + (xo1Var == null ? 0 : xo1Var.hashCode())) * 31, 31);
        xo1 xo1Var2 = this.h;
        int iB3 = fk2.b(this.i, (iB2 + (xo1Var2 == null ? 0 : xo1Var2.hashCode())) * 31, 31);
        xo1 xo1Var3 = this.j;
        int iHashCode2 = (iB3 + (xo1Var3 == null ? 0 : xo1Var3.hashCode())) * 31;
        gdg gdgVar = this.k;
        int iB4 = fk2.b(this.l, (iHashCode2 + (gdgVar == null ? 0 : gdgVar.hashCode())) * 31, 31);
        xo1 xo1Var4 = this.m;
        int iB5 = fk2.b(this.o, (this.n.hashCode() + ((iB4 + (xo1Var4 == null ? 0 : xo1Var4.hashCode())) * 31)) * 31, 31);
        xo1 xo1Var5 = this.p;
        return (iB5 + (xo1Var5 != null ? xo1Var5.hashCode() : 0)) * 31;
    }

    public final xo1 i() {
        return this.f;
    }

    public final float j() {
        return this.e;
    }

    public final jz5 k() {
        return this.n;
    }

    public final float l() {
        return this.o;
    }

    public final xo1 m() {
        return this.p;
    }

    public final ew n() {
        return this.c;
    }

    public final long o() {
        return this.a;
    }

    public final uad p() {
        return this.b;
    }

    public final String toString() {
        return "FallbackGlassPreparedDraw(size=" + ysf.e(this.a) + ", style=" + this.b + ", shapePath=" + this.c + ", mergedPaths=null, highlightAlpha=" + this.d + ", highlightRadius=" + this.e + ", highlightBrush=" + this.f + ", edgeAlpha=" + this.g + ", edgeBrush=" + this.h + ", edgeDirectAlpha=" + this.i + ", edgeDirectBrush=" + this.j + ", edgeStroke=" + this.k + ", edgeShadowAlpha=" + this.l + ", edgeShadowBrush=" + this.m + ", interaction=" + this.n + ", interactionAlpha=" + this.o + ", interactionBrush=" + this.p + ", memberLightBrushes=null)";
    }
}
