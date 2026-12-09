package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bh3 {
    public final ch3 a;
    public final v2 b;
    public final String c;

    public bh3(ch3 ch3Var, v2 v2Var, String str) {
        v2Var.getClass();
        this.a = ch3Var;
        this.b = v2Var;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh3)) {
            return false;
        }
        bh3 bh3Var = (bh3) obj;
        return this.a == bh3Var.a && e77.i(this.b, bh3Var.b) && e77.i(this.c, bh3Var.c);
    }

    public final int hashCode() {
        int iE = ee6.e(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreditSection(kind=");
        sb.append(this.a);
        sb.append(", people=");
        sb.append(this.b);
        sb.append(", department=");
        return tb2.q(sb, this.c, ")");
    }
}
