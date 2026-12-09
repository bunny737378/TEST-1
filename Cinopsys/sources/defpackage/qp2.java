package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qp2 extends jz1 {
    public final String e;
    public final String f;

    public qp2(String str, String str2) {
        str.getClass();
        this.e = str;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qp2)) {
            return false;
        }
        qp2 qp2Var = (qp2) obj;
        return e77.i(this.e, qp2Var.e) && e77.i(this.f, qp2Var.f);
    }

    public final String f0() {
        return this.e;
    }

    public final String g0() {
        return this.f;
    }

    public final int hashCode() {
        int iHashCode = this.e.hashCode() * 31;
        String str = this.f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("List(backendId=", this.e, ", ownerSlug=", this.f, ")");
    }
}
