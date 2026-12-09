package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b4j {
    public final rvb a;
    public final int b;
    public final String c;

    public b4j(rvb rvbVar, int i, String str) {
        this.a = rvbVar;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b4j)) {
            return false;
        }
        b4j b4jVar = (b4j) obj;
        return this.a.equals(b4jVar.a) && this.b == b4jVar.b && e77.i(this.c, b4jVar.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchedShow(show=");
        sb.append(this.a);
        sb.append(", episodesWatched=");
        sb.append(this.b);
        sb.append(", lastWatchedAt=");
        return tb2.q(sb, this.c, ")");
    }
}
