package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class y8h {
    public final long a;
    public final long b;
    public final float c;

    public y8h(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y8h)) {
            return false;
        }
        y8h y8hVar = (y8h) obj;
        return ili.a(this.a, y8hVar.a) && ili.a(this.b, y8hVar.b) && cf4.c(this.c, y8hVar.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + bjb.d(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        String strI = wl2.i(this.a);
        String strI2 = wl2.i(this.b);
        return tb2.q(tb2.t("TileColors(background=", strI, ", border=", strI2, ", borderWidth="), cf4.d(this.c), ")");
    }
}
