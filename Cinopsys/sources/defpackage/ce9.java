package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ce9 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final v2 h;

    public ce9(String str, String str2, String str3, String str4, int i, boolean z, boolean z2, v2 v2Var) {
        str.getClass();
        str2.getClass();
        v2Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = z;
        this.g = z2;
        this.h = v2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce9)) {
            return false;
        }
        ce9 ce9Var = (ce9) obj;
        return e77.i(this.a, ce9Var.a) && e77.i(this.b, ce9Var.b) && e77.i(this.c, ce9Var.c) && e77.i(this.d, ce9Var.d) && this.e == ce9Var.e && this.f == ce9Var.f && this.g == ce9Var.g && e77.i(this.h, ce9Var.h);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return this.h.hashCode() + tb2.d(tb2.d(bjb.b(this.e, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MediaList(id=", this.a, ", name=", this.b, ", description=");
        tb2.A(sbT, this.c, ", ownerSlug=", this.d, ", itemCount=");
        bvc.y(sbT, this.e, ", isOfficial=", this.f, ", isPrivate=");
        sbT.append(this.g);
        sbT.append(", posterUrls=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
