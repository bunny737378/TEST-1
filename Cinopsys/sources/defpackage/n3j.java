package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n3j {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public n3j(int i, int i2, int i3, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = str2;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3j)) {
            return false;
        }
        n3j n3jVar = (n3j) obj;
        return e77.i(this.a, n3jVar.a) && this.b == n3jVar.b && this.c == n3jVar.c && this.d == n3jVar.d && e77.i(this.e, n3jVar.e);
    }

    public final int hashCode() {
        int iB = bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31);
        String str = this.e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbN = b3.n("WatchedEpisodeState(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        lra.B(sbN, this.c, ", plays=", this.d, ", watchedAt=");
        return tb2.q(sbN, this.e, ")");
    }
}
