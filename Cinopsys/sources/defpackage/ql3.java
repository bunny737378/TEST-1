package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ql3 {
    public final ccd a;
    public final Boolean b;

    public ql3(ccd ccdVar) {
        this.a = ccdVar;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ql3)) {
            return false;
        }
        ql3 ql3Var = (ql3) obj;
        return e77.i(this.a, ql3Var.a) && e77.i(this.b, ql3Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "CustomerInfoDataResult(result=" + this.a + ", hadUnsyncedPurchasesBefore=" + this.b + ')';
    }

    public ql3(ccd ccdVar, Boolean bool) {
        this.a = ccdVar;
        this.b = bool;
    }
}
