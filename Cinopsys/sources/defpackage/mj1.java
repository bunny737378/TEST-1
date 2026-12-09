package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mj1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public mj1(long j, String str, String str2, String str3, String str4) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj1)) {
            return false;
        }
        mj1 mj1Var = (mj1) obj;
        return e77.i(this.a, mj1Var.a) && e77.i(this.b, mj1Var.b) && e77.i(this.c, mj1Var.c) && e77.i(this.d, mj1Var.d) && this.e == mj1Var.e;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Long.hashCode(this.e) + ((iE + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("BlockedUserEntity(key=", this.a, ", name=", this.b, ", service=");
        tb2.A(sbT, this.c, ", slugKey=", this.d, ", blockedAt=");
        return cg5.q(sbT, this.e, ")");
    }
}
