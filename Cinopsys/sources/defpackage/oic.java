package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class oic implements sic {
    public static final nic Companion = new nic();
    public final Boolean a;
    public final or1 b;

    public /* synthetic */ oic(int i, Boolean bool, or1 or1Var) {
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
        if (!(obj instanceof oic)) {
            return false;
        }
        oic oicVar = (oic) obj;
        return e77.i(this.a, oicVar.a) && this.b == oicVar.b;
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        or1 or1Var = this.b;
        return iHashCode + (or1Var != null ? or1Var.hashCode() : 0);
    }

    public final String toString() {
        return "WebCheckout(autoDismiss=" + this.a + ", openMethod=" + this.b + ')';
    }
}
