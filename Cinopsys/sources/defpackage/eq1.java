package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eq1 {
    public final dq1 a;
    public final int b;
    public final String c;
    public final int d;

    public eq1(dq1 dq1Var, int i, String str, int i2) {
        this.a = dq1Var;
        this.b = i;
        this.c = str;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eq1)) {
            return false;
        }
        eq1 eq1Var = (eq1) obj;
        return this.a == eq1Var.a && this.b == eq1Var.b && e77.i(this.c, eq1Var.c) && this.d == eq1Var.d;
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return Integer.hashCode(this.d) + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "BulkOpResult(kind=" + this.a + ", count=" + this.b + ", targetListName=" + this.c + ", skipped=" + this.d + ")";
    }

    public /* synthetic */ eq1(dq1 dq1Var, int i, String str, int i2, int i3) {
        this(dq1Var, i, (i2 & 4) != 0 ? null : str, 0);
    }
}
