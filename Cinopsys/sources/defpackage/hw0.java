package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hw0 {
    public final wv0 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final long g;
    public final String h;
    public final int i;
    public final String j;
    public final String k;
    public final int l;
    public final int m;

    public hw0(wv0 wv0Var, boolean z, boolean z2, boolean z3, String str, boolean z4, long j, String str2, int i, String str3, String str4, int i2, int i3) {
        wv0Var.getClass();
        this.a = wv0Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = str;
        this.f = z4;
        this.g = j;
        this.h = str2;
        this.i = i;
        this.j = str3;
        this.k = str4;
        this.l = i2;
        this.m = i3;
    }

    public static hw0 a(hw0 hw0Var, boolean z, long j, String str, int i, String str2, String str3, int i2, int i3, int i4) {
        wv0 wv0Var = hw0Var.a;
        boolean z2 = hw0Var.b;
        boolean z3 = hw0Var.c;
        boolean z4 = hw0Var.d;
        String str4 = hw0Var.e;
        boolean z5 = (i4 & 32) != 0 ? hw0Var.f : z;
        long j2 = (i4 & 64) != 0 ? hw0Var.g : j;
        String str5 = (i4 & 128) != 0 ? hw0Var.h : str;
        int i5 = (i4 & 256) != 0 ? hw0Var.i : i;
        String str6 = (i4 & 512) != 0 ? hw0Var.j : str2;
        String str7 = (i4 & 1024) != 0 ? hw0Var.k : str3;
        int i6 = (i4 & 2048) != 0 ? hw0Var.l : i2;
        int i7 = (i4 & 4096) != 0 ? hw0Var.m : i3;
        hw0Var.getClass();
        wv0Var.getClass();
        return new hw0(wv0Var, z2, z3, z4, str4, z5, j2, str5, i5, str6, str7, i6, i7);
    }

    public final boolean b() {
        return this.b && !this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw0)) {
            return false;
        }
        hw0 hw0Var = (hw0) obj;
        return this.a == hw0Var.a && this.b == hw0Var.b && this.c == hw0Var.c && this.d == hw0Var.d && e77.i(this.e, hw0Var.e) && this.f == hw0Var.f && this.g == hw0Var.g && e77.i(this.h, hw0Var.h) && this.i == hw0Var.i && e77.i(this.j, hw0Var.j) && e77.i(this.k, hw0Var.k) && this.l == hw0Var.l && this.m == hw0Var.m;
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iD2 = bjb.d(tb2.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31, this.g);
        String str2 = this.h;
        int iB = bjb.b(this.i, (iD2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.j;
        int iHashCode = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        return Integer.hashCode(this.m) + bjb.b(this.l, (iHashCode + (str4 != null ? str4.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendCardState(backend=");
        sb.append(this.a);
        sb.append(", signedIn=");
        sb.append(this.b);
        sb.append(", deviceOnly=");
        ee6.t(sb, this.c, ", expired=", this.d, ", userName=");
        bvc.x(this.e, ", held=", ", lastSyncAt=", sb, this.f);
        sb.append(this.g);
        sb.append(", tier=");
        sb.append(this.h);
        sb.append(", pending=");
        sb.append(this.i);
        sb.append(", avatarUrl=");
        sb.append(this.j);
        sb.append(", deviceName=");
        sb.append(this.k);
        sb.append(", needsAttention=");
        sb.append(this.l);
        sb.append(", notSaved=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ hw0(wv0 wv0Var, boolean z, boolean z2, boolean z3, String str) {
        this(wv0Var, z, z2, z3, str, false, 0L, null, 0, null, null, 0, 0);
    }
}
