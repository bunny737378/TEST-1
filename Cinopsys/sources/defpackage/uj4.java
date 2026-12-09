package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uj4 {
    public final vj4 a;
    public final v2 b;
    public final String c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final tj4 h;

    public uj4(vj4 vj4Var, v2 v2Var, String str, boolean z, String str2, boolean z2, boolean z3, tj4 tj4Var) {
        v2Var.getClass();
        this.a = vj4Var;
        this.b = v2Var;
        this.c = str;
        this.d = z;
        this.e = str2;
        this.f = z2;
        this.g = z3;
        this.h = tj4Var;
    }

    public static uj4 a(uj4 uj4Var, vj4 vj4Var, v2 v2Var, String str, boolean z, String str2, boolean z2, boolean z3, tj4 tj4Var, int i) {
        if ((i & 1) != 0) {
            vj4Var = uj4Var.a;
        }
        vj4 vj4Var2 = vj4Var;
        if ((i & 2) != 0) {
            v2Var = uj4Var.b;
        }
        v2 v2Var2 = v2Var;
        if ((i & 4) != 0) {
            str = uj4Var.c;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            z = uj4Var.d;
        }
        boolean z4 = z;
        if ((i & 16) != 0) {
            str2 = uj4Var.e;
        }
        String str4 = str2;
        if ((i & 32) != 0) {
            z2 = uj4Var.f;
        }
        boolean z5 = z2;
        boolean z6 = (i & 64) != 0 ? uj4Var.g : z3;
        tj4 tj4Var2 = (i & 128) != 0 ? uj4Var.h : tj4Var;
        uj4Var.getClass();
        vj4Var2.getClass();
        v2Var2.getClass();
        return new uj4(vj4Var2, v2Var2, str3, z4, str4, z5, z6, tj4Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj4)) {
            return false;
        }
        uj4 uj4Var = (uj4) obj;
        return this.a == uj4Var.a && e77.i(this.b, uj4Var.b) && e77.i(this.c, uj4Var.c) && this.d == uj4Var.d && e77.i(this.e, uj4Var.e) && this.f == uj4Var.f && this.g == uj4Var.g && this.h == uj4Var.h;
    }

    public final int hashCode() {
        int iE = ee6.e(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iD = tb2.d((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iD2 = tb2.d(tb2.d((iD + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f), 31, this.g);
        tj4 tj4Var = this.h;
        return iD2 + (tj4Var != null ? tj4Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DriveTabState(status=");
        sb.append(this.a);
        sb.append(", entries=");
        sb.append(this.b);
        sb.append(", pendingRestoreId=");
        bvc.x(this.c, ", restoreSettings=", ", pendingDeleteId=", sb, this.d);
        bvc.x(this.e, ", busy=", ", sharing=", sb, this.f);
        sb.append(this.g);
        sb.append(", message=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public uj4() {
        this(vj4.q, dvf.t, null, false, null, false, false, null);
    }
}
