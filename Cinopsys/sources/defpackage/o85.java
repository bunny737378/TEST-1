package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o85 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public o85(String str, String str2, String str3, String str4, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o85)) {
            return false;
        }
        o85 o85Var = (o85) obj;
        return e77.i(this.a, o85Var.a) && e77.i(this.b, o85Var.b) && e77.i(this.c, o85Var.c) && e77.i(this.d, o85Var.d) && this.e == o85Var.e;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("FeedUser(slug=", this.a, ", username=", this.b, ", displayName=");
        tb2.A(sbT, this.c, ", avatarUrl=", this.d, ", isFriend=");
        return lra.r(sbT, this.e, ")");
    }
}
