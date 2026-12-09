package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b72 extends c72 {
    public final String a;
    public final String b;
    public final Long c;

    public b72(int i, Long l, String str, String str2) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        l = (i & 4) != 0 ? null : l;
        this.a = str;
        this.b = str2;
        this.c = l;
    }

    public final String a() {
        return this.a;
    }

    public final Long b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b72)) {
            return false;
        }
        b72 b72Var = (b72) obj;
        return e77.i(this.a, b72Var.a) && e77.i(this.b, b72Var.b) && e77.i(this.c, b72Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("Success(expiresAt=", this.a, ", startedAt=", this.b, ", historyId=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
