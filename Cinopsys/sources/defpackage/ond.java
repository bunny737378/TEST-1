package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ond implements uc2 {
    public static final nnd Companion = new nnd();
    public static final zj7[] c = {e77.H(ip7.t, new vid((byte) 25)), null};
    public final sm1 a;
    public final dwg b;

    public /* synthetic */ ond(int i, sm1 sm1Var, dwg dwgVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = sm1Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = dwgVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ond)) {
            return false;
        }
        ond ondVar = (ond) obj;
        return this.a == ondVar.a && e77.i(this.b, ondVar.b);
    }

    public final int hashCode() {
        sm1 sm1Var = this.a;
        int iHashCode = (sm1Var == null ? 0 : sm1Var.hashCode()) * 31;
        dwg dwgVar = this.b;
        return iHashCode + (dwgVar != null ? dwgVar.hashCode() : 0);
    }

    public final String toString() {
        return "ScaffoldKey(tab=" + this.a + ", launch=" + this.b + ")";
    }

    public ond(sm1 sm1Var, dwg dwgVar) {
        this.a = sm1Var;
        this.b = dwgVar;
    }

    public /* synthetic */ ond(sm1 sm1Var, int i) {
        this((i & 1) != 0 ? null : sm1Var, (dwg) null);
    }
}
