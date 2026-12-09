package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o3j {
    public final int a;
    public final int b;
    public final String c;

    public o3j(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3j)) {
            return false;
        }
        o3j o3jVar = (o3j) obj;
        return this.a == o3jVar.a && this.b == o3jVar.b && e77.i(this.c, o3jVar.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(cg5.s(this.a, this.b, "WatchedEpisodeWithTimestamp(seasonNumber=", ", episodeNumber=", ", watchedAt="), this.c, ")");
    }
}
