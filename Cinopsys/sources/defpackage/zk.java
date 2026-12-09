package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zk {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final wv0 l;
    public final boolean m;
    public final wp7 n;
    public final zp7 o;
    public final boolean p;

    public zk(boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, wv0 wv0Var, boolean z11, wp7 wp7Var, zp7 zp7Var, boolean z12) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
        this.h = z7;
        this.i = z8;
        this.j = z9;
        this.k = z10;
        this.l = wv0Var;
        this.m = z11;
        this.n = wp7Var;
        this.o = zp7Var;
        this.p = z12;
    }

    public static zk a(zk zkVar, boolean z, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, wv0 wv0Var, boolean z11, wp7 wp7Var, zp7 zp7Var, boolean z12, int i2) {
        boolean z13 = (i2 & 1) != 0 ? zkVar.a : z;
        int i3 = (i2 & 2) != 0 ? zkVar.b : i;
        boolean z14 = (i2 & 4) != 0 ? zkVar.c : z2;
        boolean z15 = (i2 & 8) != 0 ? zkVar.d : z3;
        boolean z16 = (i2 & 16) != 0 ? zkVar.e : z4;
        boolean z17 = (i2 & 32) != 0 ? zkVar.f : z5;
        boolean z18 = (i2 & 64) != 0 ? zkVar.g : z6;
        boolean z19 = (i2 & 128) != 0 ? zkVar.h : z7;
        boolean z20 = (i2 & 256) != 0 ? zkVar.i : z8;
        boolean z21 = (i2 & 512) != 0 ? zkVar.j : z9;
        boolean z22 = (i2 & 1024) != 0 ? zkVar.k : z10;
        wv0 wv0Var2 = (i2 & 2048) != 0 ? zkVar.l : wv0Var;
        boolean z23 = (i2 & 4096) != 0 ? zkVar.m : z11;
        wp7 wp7Var2 = (i2 & 8192) != 0 ? zkVar.n : wp7Var;
        boolean z24 = z13;
        zp7 zp7Var2 = (i2 & 16384) != 0 ? zkVar.o : zp7Var;
        boolean z25 = (i2 & 32768) != 0 ? zkVar.p : z12;
        zkVar.getClass();
        wv0Var2.getClass();
        wp7Var2.getClass();
        return new zk(z24, i3, z14, z15, z16, z17, z18, z19, z20, z21, z22, wv0Var2, z23, wp7Var2, zp7Var2, z25);
    }

    public final boolean b() {
        return this.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zk)) {
            return false;
        }
        zk zkVar = (zk) obj;
        return this.a == zkVar.a && this.b == zkVar.b && this.c == zkVar.c && this.d == zkVar.d && this.e == zkVar.e && this.f == zkVar.f && this.g == zkVar.g && this.h == zkVar.h && this.i == zkVar.i && this.j == zkVar.j && this.k == zkVar.k && this.l == zkVar.l && this.m == zkVar.m && e77.i(this.n, zkVar.n) && this.o == zkVar.o && this.p == zkVar.p;
    }

    public final int hashCode() {
        int iHashCode = (this.n.hashCode() + tb2.d((this.l.hashCode() + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(bjb.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k)) * 31, 31, this.m)) * 31;
        zp7 zp7Var = this.o;
        return Boolean.hashCode(this.p) + ((iHashCode + (zp7Var == null ? 0 : zp7Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdvancedSettingsUiState(ignoreLeadingArticles=");
        sb.append(this.a);
        sb.append(", widgetOpacity=");
        sb.append(this.b);
        sb.append(", excludeHiddenFromStats=");
        ee6.t(sb, this.c, ", showWatchlistInWatching=", this.d, ", traktDataRemoval=");
        ee6.t(sb, this.e, ", syncDeletions=", this.f, ", includeAdult=");
        ee6.t(sb, this.g, ", showGradients=", this.h, ", inAppTrailerPlayer=");
        ee6.t(sb, this.i, ", hapticsEnabled=", this.j, ", celebrateAchievements=");
        sb.append(this.k);
        sb.append(", activeBackend=");
        sb.append(this.l);
        sb.append(", isSyncing=");
        sb.append(this.m);
        sb.append(", legacyBackup=");
        sb.append(this.n);
        sb.append(", legacyExportResult=");
        sb.append(this.o);
        sb.append(", legacyRestoreInFlight=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ zk() {
        this(false, 75, false, false, true, true, false, true, true, true, true, wv0.u, false, tp7.a, null, false);
    }
}
