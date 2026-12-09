package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z62 extends c72 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public z62(String str, String str2, String str3, String str4) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z62)) {
            return false;
        }
        z62 z62Var = (z62) obj;
        return e77.i(this.a, z62Var.a) && this.b.equals(z62Var.b) && e77.i(this.c, z62Var.c) && e77.i(this.d, z62Var.d);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(tb2.t("AlreadyCheckedIn(expiresAt=", this.a, ", currentTitle=", this.b, ", currentMediaType="), this.c, ", currentBackendId=", this.d, ")");
    }
}
