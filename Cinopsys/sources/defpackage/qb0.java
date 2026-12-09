package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qb0 {
    public final String a;
    public final pb0 b;
    public final String c;
    public final String d;
    public final String e;

    public qb0(String str, pb0 pb0Var, String str2, String str3, String str4) {
        this.a = str;
        this.b = pb0Var;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qb0)) {
            return false;
        }
        qb0 qb0Var = (qb0) obj;
        return e77.i(this.a, qb0Var.a) && this.b == qb0Var.b && e77.i(this.c, qb0Var.c) && e77.i(this.d, qb0Var.d) && e77.i(this.e, qb0Var.e);
    }

    public final int hashCode() {
        int iE = bjb.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppShortcut(id=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", uri=");
        tb2.A(sb, this.c, ", title=", this.d, ", posterUrl=");
        return tb2.q(sb, this.e, ")");
    }
}
