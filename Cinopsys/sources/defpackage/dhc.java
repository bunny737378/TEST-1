package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dhc {
    public final skg a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public dhc(skg skgVar, boolean z, String str, boolean z2, int i) {
        str = (i & 4) != 0 ? null : str;
        z2 = (i & 8) != 0 ? false : z2;
        skgVar.getClass();
        this.a = skgVar;
        this.b = z;
        this.c = str;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dhc)) {
            return false;
        }
        dhc dhcVar = (dhc) obj;
        return this.a == dhcVar.a && this.b == dhcVar.b && e77.i(this.c, dhcVar.c) && this.d == dhcVar.d;
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Boolean.hashCode(this.d) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "PullResult(category=" + this.a + ", isSuccess=" + this.b + ", error=" + this.c + ", complete=" + this.d + ")";
    }
}
