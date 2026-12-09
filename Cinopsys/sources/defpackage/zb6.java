package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zb6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public zb6(String str, String str2, String str3, String str4, String str5, long j) {
        bjb.z(str, str2, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb6)) {
            return false;
        }
        zb6 zb6Var = (zb6) obj;
        return e77.i(this.a, zb6Var.a) && e77.i(this.b, zb6Var.b) && e77.i(this.c, zb6Var.c) && e77.i(this.d, zb6Var.d) && e77.i(this.e, zb6Var.e) && this.f == zb6Var.f;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iE2 = bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        return Long.hashCode(this.f) + ((iE2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("HiddenCommentEntity(ref=", this.a, ", service=", this.b, ", authorName=");
        tb2.A(sbT, this.c, ", snippet=", this.d, ", subjectTitle=");
        sbT.append(this.e);
        sbT.append(", hiddenAt=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
