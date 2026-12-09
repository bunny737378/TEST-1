package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ltc {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final yd9 h;

    public /* synthetic */ ltc(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this(i, i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? 0 : i6, (i7 & 64) == 0, null);
    }

    public static ltc a(ltc ltcVar, yd9 yd9Var) {
        int i = ltcVar.a;
        int i2 = ltcVar.b;
        int i3 = ltcVar.c;
        int i4 = ltcVar.d;
        int i5 = ltcVar.e;
        int i6 = ltcVar.f;
        ltcVar.getClass();
        return new ltc(i, i2, i3, i4, i5, i6, false, yd9Var);
    }

    public final int b() {
        return pv2.l0(new int[]{this.d, this.e, this.f}, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ltc)) {
            return false;
        }
        ltc ltcVar = (ltc) obj;
        return this.a == ltcVar.a && this.b == ltcVar.b && this.c == ltcVar.c && this.d == ltcVar.d && this.e == ltcVar.e && this.f == ltcVar.f && this.g == ltcVar.g && e77.i(this.h, ltcVar.h);
    }

    public final int hashCode() {
        int iD = tb2.d(bjb.b(this.f, bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31, this.g);
        yd9 yd9Var = this.h;
        return iD + (yd9Var == null ? 0 : yd9Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "RatingBreakdownByType(rating=", ", totalCount=", ", movieCount=");
        lra.B(sbS, this.c, ", showCount=", this.d, ", seasonCount=");
        lra.B(sbS, this.e, ", episodeCount=", this.f, ", isLoading=");
        sbS.append(this.g);
        sbS.append(", error=");
        sbS.append(this.h);
        sbS.append(")");
        return sbS.toString();
    }

    public ltc(int i, int i2, int i3, int i4, int i5, int i6, boolean z, yd9 yd9Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
        this.h = yd9Var;
    }
}
