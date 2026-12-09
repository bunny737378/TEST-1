package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dab {
    public final sx6 a;
    public final boolean b;

    public dab(sx6 sx6Var, boolean z) {
        this.a = sx6Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dab)) {
            return false;
        }
        dab dabVar = (dab) obj;
        return this.a.equals(dabVar.a) && this.b == dabVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PaywallGate(visible=" + this.a + ", restLocked=" + this.b + ")";
    }
}
