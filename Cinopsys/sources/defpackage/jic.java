package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jic implements sic {
    public static final iic Companion = new iic();
    public final fic a;
    public final Boolean b;
    public final or1 c;

    public /* synthetic */ jic(int i, fic ficVar, Boolean bool, or1 or1Var) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, hic.a.e());
            throw null;
        }
        this.a = ficVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = or1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jic)) {
            return false;
        }
        jic jicVar = (jic) obj;
        return e77.i(this.a, jicVar.a) && e77.i(this.b, jicVar.b) && this.c == jicVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        or1 or1Var = this.c;
        return iHashCode2 + (or1Var != null ? or1Var.hashCode() : 0);
    }

    public final String toString() {
        return "CustomWebCheckout(customUrl=" + this.a + ", autoDismiss=" + this.b + ", openMethod=" + this.c + ')';
    }
}
