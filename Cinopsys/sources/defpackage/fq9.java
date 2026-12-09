package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fq9 {
    public final Boolean a;
    public final Boolean b;

    public fq9(boolean z, boolean z2) {
        this.a = Boolean.valueOf(z);
        this.b = Boolean.valueOf(z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq9)) {
            return false;
        }
        fq9 fq9Var = (fq9) obj;
        return e77.i(this.a, fq9Var.a) && e77.i(this.b, fq9Var.b);
    }

    public final int hashCode() {
        int iHashCode = ((z0e.q.hashCode() * 31) + 1231) * 31;
        Boolean bool = this.a;
        int iHashCode2 = (iHashCode + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        Boolean bool2 = this.b;
        return ((iHashCode2 + (bool2 != null ? Boolean.hashCode(bool2.booleanValue()) : 0)) * 31) + 1231;
    }

    public fq9() {
        this.b = null;
        this.a = null;
    }
}
