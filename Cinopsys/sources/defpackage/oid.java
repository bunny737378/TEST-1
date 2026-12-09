package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oid {
    public final String a;
    public final int b;
    public final o37 c;
    public final boolean d;

    public oid(String str, int i, o37 o37Var, boolean z) {
        this.a = str;
        this.b = i;
        this.c = o37Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oid)) {
            return false;
        }
        oid oidVar = (oid) obj;
        return e77.i(this.a, oidVar.a) && this.b == oidVar.b && e77.i(this.c, oidVar.c) && this.d == oidVar.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iB = bjb.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        o37 o37Var = this.c;
        return Boolean.hashCode(this.d) + ((iB + (o37Var != null ? o37Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("RunSummary(range=", this.b, this.a, ", minutes=", ", startAt=");
        sbN.append(this.c);
        sbN.append(", bulk=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
