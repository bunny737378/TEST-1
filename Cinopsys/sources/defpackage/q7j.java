package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q7j {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public q7j(int i, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q7j)) {
            return false;
        }
        q7j q7jVar = (q7j) obj;
        return this.a == q7jVar.a && e77.i(this.b, q7jVar.b) && e77.i(this.c, q7jVar.c) && e77.i(this.d, q7jVar.d);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return cg5.r(tb2.s("WatchlistMovieTmdbRef(tmdbId=", this.a, ", backendId=", this.b, ", title="), this.c, ", imdbId=", this.d, ")");
    }
}
