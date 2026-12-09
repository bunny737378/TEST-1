package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u8g {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public u8g(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u8g)) {
            return false;
        }
        u8g u8gVar = (u8g) obj;
        return ili.a(this.a, u8gVar.a) && ili.a(this.b, u8gVar.b) && ili.a(this.c, u8gVar.c) && ili.a(this.d, u8gVar.d) && this.e == u8gVar.e && this.f == u8gVar.f && this.g == u8gVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + tb2.d(tb2.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 961, this.f);
    }

    public final String toString() {
        String strI = wl2.i(this.a);
        String strI2 = wl2.i(this.b);
        String strI3 = wl2.i(this.c);
        String strI4 = wl2.i(this.d);
        StringBuilder sbT = tb2.t("StatsPaletteInputs(accent=", strI, ", background=", strI2, ", surfaceVariant=");
        tb2.A(sbT, strI3, ", onSurface=", strI4, ", isDark=");
        ee6.t(sbT, this.e, ", isAmoled=", this.f, ", pageTint=null, increaseContrast=");
        return lra.r(sbT, this.g, ")");
    }
}
