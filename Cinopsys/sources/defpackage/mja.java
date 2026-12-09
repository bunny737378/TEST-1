package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mja {
    public final boolean a;
    public final sja b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;

    public mja(boolean z, sja sjaVar, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.a = z;
        this.b = sjaVar;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
        this.h = z7;
        this.i = z8;
        this.j = z9;
        this.k = i;
        this.l = z10;
        this.m = z11;
        this.n = z12;
        this.o = z13;
    }

    public static mja a(mja mjaVar, boolean z, sja sjaVar, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, boolean z10, boolean z11, boolean z12, boolean z13, int i2) {
        boolean z14 = (i2 & 1) != 0 ? mjaVar.a : z;
        sja sjaVar2 = (i2 & 2) != 0 ? mjaVar.b : sjaVar;
        boolean z15 = (i2 & 4) != 0 ? mjaVar.c : z2;
        boolean z16 = (i2 & 8) != 0 ? mjaVar.d : z3;
        boolean z17 = (i2 & 16) != 0 ? mjaVar.e : z4;
        boolean z18 = (i2 & 32) != 0 ? mjaVar.f : z5;
        boolean z19 = (i2 & 64) != 0 ? mjaVar.g : z6;
        boolean z20 = (i2 & 128) != 0 ? mjaVar.h : z7;
        boolean z21 = (i2 & 256) != 0 ? mjaVar.i : z8;
        boolean z22 = (i2 & 512) != 0 ? mjaVar.j : z9;
        int i3 = (i2 & 1024) != 0 ? mjaVar.k : i;
        boolean z23 = (i2 & 2048) != 0 ? mjaVar.l : z10;
        boolean z24 = (i2 & 4096) != 0 ? mjaVar.m : z11;
        boolean z25 = (i2 & 8192) != 0 ? mjaVar.n : z12;
        boolean z26 = (i2 & 16384) != 0 ? mjaVar.o : z13;
        mjaVar.getClass();
        sjaVar2.getClass();
        return new mja(z14, sjaVar2, z15, z16, z17, z18, z19, z20, z21, z22, i3, z23, z24, z25, z26);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mja)) {
            return false;
        }
        mja mjaVar = (mja) obj;
        return this.a == mjaVar.a && this.b == mjaVar.b && this.c == mjaVar.c && this.d == mjaVar.d && this.e == mjaVar.e && this.f == mjaVar.f && this.g == mjaVar.g && this.h == mjaVar.h && this.i == mjaVar.i && this.j == mjaVar.j && this.k == mjaVar.k && this.l == mjaVar.l && this.m == mjaVar.m && this.n == mjaVar.n && this.o == mjaVar.o;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.o) + tb2.d(tb2.d(tb2.d(bjb.b(this.k, tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31), 31, this.l), 31, this.m), 31, this.n);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotificationSettingsState(notificationsEnabled=");
        sb.append(this.a);
        sb.append(", notificationTiming=");
        sb.append(this.b);
        sb.append(", showUpcomingMovies=");
        ee6.t(sb, this.c, ", showUpcomingEpisodes=", this.d, ", notifyOnHoldEpisodes=");
        ee6.t(sb, this.e, ", showCheckInNotification=", this.f, ", notifyOnMyServices=");
        ee6.t(sb, this.g, ", notifyDigitalRelease=", this.h, ", personSkipTracked=");
        ee6.t(sb, this.i, ", personSkipSelf=", this.j, ", myServicesCount=");
        bvc.y(sb, this.k, ", showPermissionSheet=", this.l, ", exactAlarmNeeded=");
        ee6.t(sb, this.m, ", showExactAlarmSheet=", this.n, ", backgroundRestricted=");
        return lra.r(sb, this.o, ")");
    }

    public /* synthetic */ mja() {
        this(false, sja.v, true, true, true, true, false, false, true, true, 0, false, false, false, false);
    }
}
