package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pr2 extends sy1 {
    public final String k;
    public final String l;

    public pr2(String str, String str2) {
        str.getClass();
        this.k = str;
        this.l = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr2)) {
            return false;
        }
        pr2 pr2Var = (pr2) obj;
        return e77.i(this.k, pr2Var.k) && e77.i(this.l, pr2Var.l);
    }

    public final int hashCode() {
        int iHashCode = this.k.hashCode() * 31;
        String str = this.l;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("Movie(backendId=", this.k, ", title=", this.l, ")");
    }
}
