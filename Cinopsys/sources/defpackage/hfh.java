package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hfh {
    public static final gfh Companion = new gfh();
    public final String a;
    public final String b;

    public /* synthetic */ hfh(int i, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, ffh.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hfh)) {
            return false;
        }
        hfh hfhVar = (hfh) obj;
        return e77.i(this.a, hfhVar.a) && e77.i(this.b, hfhVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("TmdbContentRating(iso31661=", this.a, ", rating=", this.b, ")");
    }
}
