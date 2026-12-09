package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hke {
    public final String a;
    public final String b;
    public final mx6 c;
    public final mx6 d;
    public final mx6 e;
    public final mx6 f;
    public final int g;
    public final int h;

    public hke(String str, String str2, mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, mx6 mx6Var4, int i, int i2) {
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        this.a = str;
        this.b = str2;
        this.c = mx6Var;
        this.d = mx6Var2;
        this.e = mx6Var3;
        this.f = mx6Var4;
        this.g = i;
        this.h = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hke)) {
            return false;
        }
        hke hkeVar = (hke) obj;
        return this.a.equals(hkeVar.a) && e77.i(this.b, hkeVar.b) && e77.i(this.c, hkeVar.c) && e77.i(this.d, hkeVar.d) && e77.i(this.e, hkeVar.e) && e77.i(this.f, hkeVar.f) && this.g == hkeVar.g && this.h == hkeVar.h;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Integer.hashCode(this.h) + bjb.b(this.g, fk2.d(this.f, fk2.d(this.e, fk2.d(this.d, fk2.d(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("Heatmap(title=", this.a, ", subtitle=", this.b, ", levels=");
        fk2.w(sbT, this.c, ", halves=", this.d, ", months=");
        fk2.w(sbT, this.e, ", monthStarts=", this.f, ", streakStart=");
        return cg5.p(sbT, this.g, ", streakEnd=", this.h, ")");
    }
}
