package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kd7 {
    public static final kd7 c = new kd7(null, null);
    public final ld7 a;
    public final eki b;

    public kd7(ld7 ld7Var, eki ekiVar) {
        String str;
        this.a = ld7Var;
        this.b = ekiVar;
        if ((ld7Var == null) == (ekiVar == null)) {
            return;
        }
        if (ld7Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + ld7Var + " requires type to be specified.";
        }
        ds.g(str);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd7)) {
            return false;
        }
        kd7 kd7Var = (kd7) obj;
        return this.a == kd7Var.a && e77.i(this.b, kd7Var.b);
    }

    public final int hashCode() {
        ld7 ld7Var = this.a;
        int iHashCode = (ld7Var == null ? 0 : ld7Var.hashCode()) * 31;
        eki ekiVar = this.b;
        return iHashCode + (ekiVar != null ? ekiVar.hashCode() : 0);
    }

    public final String toString() {
        ld7 ld7Var = this.a;
        int i = ld7Var == null ? -1 : jd7.a[ld7Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        eki ekiVar = this.b;
        if (i == 1) {
            return String.valueOf(ekiVar);
        }
        if (i == 2) {
            return "in " + ekiVar;
        }
        if (i != 3) {
            qp3.c();
            return null;
        }
        return "out " + ekiVar;
    }
}
