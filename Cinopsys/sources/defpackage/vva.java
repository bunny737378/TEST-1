package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vva {
    public final String a;
    public final ym9 b;

    public vva(String str, ym9 ym9Var) {
        str.getClass();
        ym9Var.getClass();
        this.a = str;
        this.b = ym9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vva)) {
            return false;
        }
        vva vvaVar = (vva) obj;
        return e77.i(this.a, vvaVar.a) && e77.i(this.b, vvaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OutsideChange(titleId=" + this.a + ", intent=" + this.b + ")";
    }
}
