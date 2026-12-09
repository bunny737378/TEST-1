package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mhh {
    public static final lhh Companion = new lhh();
    public final int a;
    public final String b;
    public final String c;

    public /* synthetic */ mhh(int i, int i2, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, khh.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mhh)) {
            return false;
        }
        mhh mhhVar = (mhh) obj;
        return this.a == mhhVar.a && e77.i(this.b, mhhVar.b) && e77.i(this.c, mhhVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(tb2.s("TmdbFindMovieResult(id=", this.a, ", title=", this.b, ", releaseDate="), this.c, ")");
    }
}
