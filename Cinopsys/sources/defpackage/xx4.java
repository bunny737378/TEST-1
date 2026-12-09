package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xx4 {
    public final int a;
    public final String b;

    public xx4(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xx4)) {
            return false;
        }
        xx4 xx4Var = (xx4) obj;
        return this.a == xx4Var.a && e77.i(this.b, xx4Var.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("EpisodeWatchedTimestamp(episodeNumber=", this.a, ", watchedAt=", this.b, ")");
    }
}
