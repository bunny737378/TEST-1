package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class by7 implements gz7 {
    public final String a;
    public final int b;
    public final int c;
    public final Integer d;
    public final String e;
    public final String f;

    public by7(int i, int i2, Integer num, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = num;
        this.e = str2;
        this.f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof by7)) {
            return false;
        }
        by7 by7Var = (by7) obj;
        return e77.i(this.a, by7Var.a) && this.b == by7Var.b && this.c == by7Var.c && e77.i(this.d, by7Var.d) && e77.i(this.e, by7Var.e) && e77.i(this.f, by7Var.f);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        Integer num = this.d;
        int iE = bjb.e((iB + (num == null ? 0 : num.hashCode())) * 31, 31, this.e);
        String str = this.f;
        return iE + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("OpenEpisodeSheet(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        sbN.append(this.c);
        sbN.append(", showTmdbId=");
        sbN.append(this.d);
        sbN.append(", showTitle=");
        return cg5.r(sbN, this.e, ", posterUrl=", this.f, ")");
    }
}
