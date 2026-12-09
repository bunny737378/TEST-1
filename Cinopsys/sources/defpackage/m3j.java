package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m3j {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public m3j(String str, int i, int i2, String str2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m3j)) {
            return false;
        }
        m3j m3jVar = (m3j) obj;
        return e77.i(this.a, m3jVar.a) && this.b == m3jVar.b && this.c == m3jVar.c && e77.i(this.d, m3jVar.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return b3.k(this.c, ", watchedAt=", this.d, ")", b3.n("WatchedEpisodeKey(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="));
    }
}
