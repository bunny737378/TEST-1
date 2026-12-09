package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qr2 extends sy1 {
    public final String k;
    public final int l;
    public final String m;

    public qr2(int i, String str, String str2) {
        str.getClass();
        this.k = str;
        this.l = i;
        this.m = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr2)) {
            return false;
        }
        qr2 qr2Var = (qr2) obj;
        return e77.i(this.k, qr2Var.k) && this.l == qr2Var.l && e77.i(this.m, qr2Var.m);
    }

    public final int hashCode() {
        int iB = bjb.b(this.l, this.k.hashCode() * 31, 31);
        String str = this.m;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(b3.n("Season(showBackendId=", this.l, this.k, ", seasonNumber=", ", title="), this.m, ")");
    }
}
