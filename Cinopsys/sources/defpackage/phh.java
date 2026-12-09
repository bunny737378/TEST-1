package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class phh {
    public static final ohh Companion = new ohh();
    public final int a;
    public final String b;

    public /* synthetic */ phh(int i, int i2, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, nhh.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof phh)) {
            return false;
        }
        phh phhVar = (phh) obj;
        return this.a == phhVar.a && e77.i(this.b, phhVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("TmdbFindPersonResult(id=", this.a, ", name=", this.b, ")");
    }
}
