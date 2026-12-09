package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rz8 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public rz8(String str, int i, int i2, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final String a() {
        return this.a + ":" + this.b + ":" + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz8)) {
            return false;
        }
        rz8 rz8Var = (rz8) obj;
        return this.a.equals(rz8Var.a) && this.b == rz8Var.b && this.c == rz8Var.c && e77.i(this.d, rz8Var.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return b3.k(this.c, ", watchedAt=", this.d, ")", b3.n("EpisodeWatchMark(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="));
    }
}
