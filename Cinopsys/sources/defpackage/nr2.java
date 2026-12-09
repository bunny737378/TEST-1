package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nr2 extends sy1 {
    public final String k;
    public final int l;
    public final int m;
    public final String n;

    public nr2(String str, int i, int i2, String str2) {
        str.getClass();
        this.k = str;
        this.l = i;
        this.m = i2;
        this.n = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr2)) {
            return false;
        }
        nr2 nr2Var = (nr2) obj;
        return e77.i(this.k, nr2Var.k) && this.l == nr2Var.l && this.m == nr2Var.m && e77.i(this.n, nr2Var.n);
    }

    public final int hashCode() {
        int iB = bjb.b(this.m, bjb.b(this.l, this.k.hashCode() * 31, 31), 31);
        String str = this.n;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return b3.k(this.m, ", title=", this.n, ")", b3.n("Episode(showBackendId=", this.l, this.k, ", seasonNumber=", ", episodeNumber="));
    }
}
