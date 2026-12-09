package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yhh {
    public static final xhh Companion = new xhh();
    public final int a;
    public final String b;
    public final String c;

    public /* synthetic */ yhh(int i, int i2, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, whh.a.e());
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
        if (!(obj instanceof yhh)) {
            return false;
        }
        yhh yhhVar = (yhh) obj;
        return this.a == yhhVar.a && e77.i(this.b, yhhVar.b) && e77.i(this.c, yhhVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(tb2.s("TmdbFindTvResult(id=", this.a, ", name=", this.b, ", firstAirDate="), this.c, ")");
    }
}
