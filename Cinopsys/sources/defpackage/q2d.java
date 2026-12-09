package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q2d {
    public final String a;
    public final String b;
    public final String c;

    public q2d(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q2d)) {
            return false;
        }
        q2d q2dVar = (q2d) obj;
        return this.a.equals(q2dVar.a) && this.b.equals(q2dVar.b) && e77.i(this.c, q2dVar.c);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(tb2.t("ReleaseDateRow(type=", this.a, ", date=", this.b, ", certification="), this.c, ")");
    }
}
