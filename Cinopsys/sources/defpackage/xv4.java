package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xv4 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final boolean e;

    public xv4(String str, int i, int i2, String str2, boolean z) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = z;
    }

    public final int a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv4)) {
            return false;
        }
        xv4 xv4Var = (xv4) obj;
        return e77.i(this.a, xv4Var.a) && this.b == xv4Var.b && this.c == xv4Var.c && e77.i(this.d, xv4Var.d) && this.e == xv4Var.e;
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return Boolean.hashCode(this.e) + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("EpisodeProgressRow(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        fk2.u(this.c, ", firstAired=", this.d, ", isWatched=", sbN);
        return lra.r(sbN, this.e, ")");
    }
}
