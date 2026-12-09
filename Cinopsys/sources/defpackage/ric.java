package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ric implements sic {
    public static final qic Companion = new qic();
    public final Boolean a;
    public final or1 b;

    public /* synthetic */ ric(int i, Boolean bool, or1 or1Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = or1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ric)) {
            return false;
        }
        ric ricVar = (ric) obj;
        return e77.i(this.a, ricVar.a) && this.b == ricVar.b;
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        or1 or1Var = this.b;
        return iHashCode + (or1Var != null ? or1Var.hashCode() : 0);
    }

    public final String toString() {
        return "WebProductSelection(autoDismiss=" + this.a + ", openMethod=" + this.b + ')';
    }
}
