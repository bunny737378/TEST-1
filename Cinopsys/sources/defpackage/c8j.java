package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c8j {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public c8j(int i, String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.c;
    }

    public final int d() {
        return this.a;
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8j)) {
            return false;
        }
        c8j c8jVar = (c8j) obj;
        return this.a == c8jVar.a && e77.i(this.b, c8jVar.b) && e77.i(this.c, c8jVar.c) && e77.i(this.d, c8jVar.d) && this.e == c8jVar.e;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Boolean.hashCode(this.e) + ((iE + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("WatchlistShowTmdbRef(tmdbId=", this.a, ", backendId=", this.b, ", title=");
        tb2.A(sbS, this.c, ", englishTitle=", this.d, ", isAnime=");
        return lra.r(sbS, this.e, ")");
    }
}
