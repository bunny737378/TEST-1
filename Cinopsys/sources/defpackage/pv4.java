package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pv4 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public pv4(String str, int i, int i2, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pv4)) {
            return false;
        }
        pv4 pv4Var = (pv4) obj;
        return e77.i(this.a, pv4Var.a) && this.b == pv4Var.b && this.c == pv4Var.c && e77.i(this.d, pv4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return b3.k(this.c, ", maxWatchedAt=", this.d, ")", b3.n("EpisodeHistoryMaxWatched(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="));
    }
}
