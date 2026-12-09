package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class or2 extends sy1 {
    public final String k;
    public final String l;

    public or2(String str, String str2) {
        str.getClass();
        this.k = str;
        this.l = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof or2)) {
            return false;
        }
        or2 or2Var = (or2) obj;
        return e77.i(this.k, or2Var.k) && e77.i(this.l, or2Var.l);
    }

    public final int hashCode() {
        int iHashCode = this.k.hashCode() * 31;
        String str = this.l;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("List(listBackendId=", this.k, ", ownerSlug=", this.l, ")");
    }
}
