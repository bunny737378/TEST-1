package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d92 {
    public final String a;
    public final int b;
    public final int c;

    public d92(int i, int i2, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d92)) {
            return false;
        }
        d92 d92Var = (d92) obj;
        return e77.i(this.a, d92Var.a) && this.b == d92Var.b && this.c == d92Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("CheckedInEpisodeKey(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="), this.c, ")");
    }
}
