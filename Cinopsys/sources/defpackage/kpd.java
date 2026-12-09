package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kpd {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final int i;
    public final int j;

    public kpd(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, int i, int i2) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = i;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kpd)) {
            return false;
        }
        kpd kpdVar = (kpd) obj;
        return this.a == kpdVar.a && this.b == kpdVar.b && this.c == kpdVar.c && this.d == kpdVar.d && this.e == kpdVar.e && this.f == kpdVar.f && this.g == kpdVar.g && this.h == kpdVar.h && this.i == kpdVar.i && this.j == kpdVar.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + bjb.b(this.i, bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31);
    }

    public final String toString() {
        StringBuilder sbU = bjb.u(this.a, "ScreenTimeStats(totalMinutes=", ", totalMinutesChange=");
        sbU.append(this.b);
        bjb.B(sbU, ", averagePerDayMinutes=", this.c, ", averagePerDayMinutesChange=");
        sbU.append(this.d);
        bjb.B(sbU, ", showsMinutes=", this.e, ", showsMinutesChange=");
        sbU.append(this.f);
        bjb.B(sbU, ", moviesMinutes=", this.g, ", moviesMinutesChange=");
        sbU.append(this.h);
        sbU.append(", wakingHoursPercent=");
        sbU.append(this.i);
        sbU.append(", wakingHoursPercentChange=");
        sbU.append(this.j);
        sbU.append(")");
        return sbU.toString();
    }
}
