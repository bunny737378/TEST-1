package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class r5d {
    public final float a;
    public final float b;
    public final float c;
    public final long d;
    public final long e;
    public final List f;
    public final float g;
    public final long h;
    public final xo1 i;
    public final xo1 j;
    public final boolean k;
    public final s96 l;
    public final byte m;

    /* JADX WARN: Multi-variable type inference failed */
    public r5d(float f, float f2, float f3, long j, long j2, List list, float f4, long j3, xo1 xo1Var, xo1 xo1Var2, boolean z, s96 s96Var, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = j;
        this.e = j2;
        this.f = list;
        this.g = f4;
        this.h = j3;
        this.i = xo1Var;
        this.j = xo1Var2;
        this.k = z;
        this.l = s96Var;
        this.m = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5d)) {
            return false;
        }
        r5d r5dVar = (r5d) obj;
        return cf4.c(this.a, r5dVar.a) && Float.compare(this.b, r5dVar.b) == 0 && Float.compare(this.c, r5dVar.c) == 0 && ysf.a(this.d, r5dVar.d) && rma.c(this.e, r5dVar.e) && this.f.equals(r5dVar.f) && Float.compare(this.g, r5dVar.g) == 0 && ili.a(this.h, r5dVar.h) && e77.i(this.i, r5dVar.i) && e77.i(this.j, r5dVar.j) && this.k == r5dVar.k && e77.i(this.l, r5dVar.l) && this.m == r5dVar.m;
    }

    public final int hashCode() {
        int iD = bjb.d(fk2.b(this.g, bjb.f(bjb.d(bjb.d(fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e), 31, this.f), 31), 31, this.h);
        xo1 xo1Var = this.i;
        int iHashCode = (iD + (xo1Var == null ? 0 : xo1Var.hashCode())) * 31;
        xo1 xo1Var2 = this.j;
        int iD2 = tb2.d((iHashCode + (xo1Var2 == null ? 0 : xo1Var2.hashCode())) * 31, 31, this.k);
        s96 s96Var = this.l;
        return Integer.hashCode(this.m) + ((iD2 + (s96Var != null ? s96Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strD = cf4.d(this.a);
        String strE = ysf.e(this.d);
        String strK = rma.k(this.e);
        String strI = wl2.i(this.h);
        String strR = i53.R(this.m);
        StringBuilder sb = new StringBuilder("RenderEffectParams(blurRadius=");
        sb.append(strD);
        sb.append(", noiseFactor=");
        sb.append(this.b);
        sb.append(", scale=");
        sb.append(this.c);
        sb.append(", contentSize=");
        sb.append(strE);
        sb.append(", contentOffset=");
        b3.x(sb, strK, ", colorEffects=", this.f, ", colorEffectsAlphaModulate=");
        sb.append(this.g);
        sb.append(", backgroundColor=");
        sb.append(strI);
        sb.append(", mask=");
        sb.append(this.i);
        sb.append(", progressiveMask=");
        sb.append(this.j);
        sb.append(", retainInputWhenMasked=");
        sb.append(this.k);
        sb.append(", progressive=");
        sb.append(this.l);
        sb.append(", blurTileMode=");
        return tb2.q(sb, strR, ")");
    }
}
