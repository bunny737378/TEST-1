package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xzh {
    public static final wzh Companion = new wzh();
    public final int a;
    public final String b;

    public /* synthetic */ xzh(int i, int i2, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, vzh.a.e());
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
        if (!(obj instanceof xzh)) {
            return false;
        }
        xzh xzhVar = (xzh) obj;
        return this.a == xzhVar.a && e77.i(this.b, xzhVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("TraktListIds(trakt=", this.a, ", slug=", this.b, ")");
    }
}
