package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fv0 {
    public final String a;
    public final ev0 b;

    public fv0(String str, ev0 ev0Var) {
        this.a = str;
        this.b = ev0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fv0)) {
            return false;
        }
        fv0 fv0Var = (fv0) obj;
        return this.a.equals(fv0Var.a) && this.b == fv0Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BackLine(text=" + this.a + ", role=" + this.b + ")";
    }
}
