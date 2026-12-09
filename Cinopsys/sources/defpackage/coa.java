package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class coa extends k6a {
    public final boa a;
    public final ns7 b;

    public coa(ns7 ns7Var, boa boaVar) {
        boaVar.getClass();
        this.a = boaVar;
        this.b = ns7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof coa)) {
            return false;
        }
        coa coaVar = (coa) obj;
        return e77.i(this.a, coaVar.a) && e77.i(this.b, coaVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ns7 ns7Var = this.b;
        return iHashCode + (ns7Var == null ? 0 : ns7Var.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.a + ", owner=" + this.b + ')';
    }
}
