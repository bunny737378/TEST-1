package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j71 {
    public final String a;
    public final long b;
    public final long c;
    public final String d;
    public final boolean e;
    public final boolean f;

    public j71(String str, long j, long j2, String str2, boolean z, boolean z2) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = str2;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j71)) {
            return false;
        }
        j71 j71Var = (j71) obj;
        return this.a.equals(j71Var.a) && this.b == j71Var.b && this.c == j71Var.c && e77.i(this.d, j71Var.d) && this.e == j71Var.e && this.f == j71Var.f;
    }

    public final int hashCode() {
        int iD = bjb.d(bjb.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Boolean.hashCode(this.f) + tb2.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackupRowModel(id=");
        sb.append(this.a);
        sb.append(", dateMillis=");
        sb.append(this.b);
        bjb.B(sb, ", sizeBytes=", this.c, ", appVersion=");
        bvc.x(this.d, ", isNewest=", ", isLegacy=", sb, this.e);
        return lra.r(sb, this.f, ")");
    }
}
