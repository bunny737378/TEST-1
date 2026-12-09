package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l82 extends o82 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public l82(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l82)) {
            return false;
        }
        l82 l82Var = (l82) obj;
        return e77.i(this.a, l82Var.a) && e77.i(this.b, l82Var.b) && e77.i(this.c, l82Var.c) && e77.i(this.d, l82Var.d);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + 1231;
    }

    public final String toString() {
        return cg5.r(tb2.t("Conflict(expiresAt=", this.a, ", currentTitle=", this.b, ", currentMediaType="), this.c, ", currentBackendId=", this.d, ", remote=true)");
    }
}
