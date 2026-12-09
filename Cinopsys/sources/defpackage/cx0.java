package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class cx0 extends fy0 {
    public static final bx0 Companion = new bx0();
    public final String b;
    public final int c;
    public final String d;
    public final long e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final Long o;
    public final String p;
    public final String q;
    public final Integer r;
    public final Boolean s;
    public final String t;
    public final String u;
    public final Integer v;
    public final String w;
    public final String x;

    public /* synthetic */ cx0(int i, String str, int i2, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Long l, String str12, String str13, Integer num, Boolean bool, String str14, String str15, Integer num2, String str16, String str17) {
        if (4015 != (i & 4015)) {
            n7b.c0(i, 4015, ax0.a.e());
            throw null;
        }
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = j;
        if ((i & 16) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        this.g = str4;
        if ((i & 64) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        this.i = str6;
        this.j = str7;
        this.k = str8;
        this.l = str9;
        this.m = str10;
        if ((i & 4096) == 0) {
            this.n = null;
        } else {
            this.n = str11;
        }
        if ((i & 8192) == 0) {
            this.o = null;
        } else {
            this.o = l;
        }
        if ((i & 16384) == 0) {
            this.p = null;
        } else {
            this.p = str12;
        }
        if ((32768 & i) == 0) {
            this.q = null;
        } else {
            this.q = str13;
        }
        if ((65536 & i) == 0) {
            this.r = null;
        } else {
            this.r = num;
        }
        if ((131072 & i) == 0) {
            this.s = null;
        } else {
            this.s = bool;
        }
        if ((262144 & i) == 0) {
            this.t = null;
        } else {
            this.t = str14;
        }
        if ((524288 & i) == 0) {
            this.u = null;
        } else {
            this.u = str15;
        }
        if ((1048576 & i) == 0) {
            this.v = null;
        } else {
            this.v = num2;
        }
        if ((2097152 & i) == 0) {
            this.w = null;
        } else {
            this.w = str16;
        }
        if ((i & 4194304) == 0) {
            this.x = null;
        } else {
            this.x = str17;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx0)) {
            return false;
        }
        cx0 cx0Var = (cx0) obj;
        return e77.i(this.b, cx0Var.b) && this.c == cx0Var.c && e77.i(this.d, cx0Var.d) && this.e == cx0Var.e && e77.i(this.f, cx0Var.f) && e77.i(this.g, cx0Var.g) && e77.i(this.h, cx0Var.h) && e77.i(this.i, cx0Var.i) && e77.i(this.j, cx0Var.j) && e77.i(this.k, cx0Var.k) && e77.i(this.l, cx0Var.l) && e77.i(this.m, cx0Var.m) && e77.i(this.n, cx0Var.n) && e77.i(this.o, cx0Var.o) && e77.i(this.p, cx0Var.p) && e77.i(this.q, cx0Var.q) && e77.i(this.r, cx0Var.r) && e77.i(this.s, cx0Var.s) && e77.i(this.t, cx0Var.t) && e77.i(this.u, cx0Var.u) && e77.i(this.v, cx0Var.v) && e77.i(this.w, cx0Var.w) && e77.i(this.x, cx0Var.x);
    }

    public final int hashCode() {
        int iD = bjb.d(bjb.e(bjb.b(this.c, this.b.hashCode() * 31, 31), 31, this.d), 31, this.e);
        String str = this.f;
        int iE = bjb.e((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.g);
        String str2 = this.h;
        int iHashCode = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iE2 = bjb.e((iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.j);
        String str4 = this.k;
        int iE3 = bjb.e(bjb.e((iE2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.l), 31, this.m);
        String str5 = this.n;
        int iHashCode2 = (iE3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.o;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str6 = this.p;
        int iHashCode4 = (iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.q;
        int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.r;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.s;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str8 = this.t;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.u;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num2 = this.v;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str10 = this.w;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.x;
        return iHashCode11 + (str11 != null ? str11.hashCode() : 0);
    }

    @Override // defpackage.xy4
    public final String toString() {
        StringBuilder sb = new StringBuilder("Ad(id=");
        sb.append(this.b);
        sb.append(", version=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", timestamp=");
        sb.append(this.e);
        sb.append(", networkName=");
        sb.append(this.f);
        sb.append(", mediatorName=");
        sb.append(this.g);
        sb.append(", adFormat=");
        sb.append(this.h);
        sb.append(", placement=");
        sb.append(this.i);
        sb.append(", adUnitId=");
        sb.append(this.j);
        sb.append(", impressionId=");
        sb.append(this.k);
        sb.append(", appUserID=");
        sb.append(this.l);
        sb.append(", appSessionID=");
        sb.append(this.m);
        sb.append(", captureMethod=");
        sb.append(this.n);
        sb.append(", revenueMicros=");
        sb.append(this.o);
        sb.append(", currency=");
        sb.append(this.p);
        sb.append(", precision=");
        sb.append(this.q);
        sb.append(", mediatorErrorCode=");
        sb.append(this.r);
        sb.append(", rewardVerificationEnabled=");
        sb.append(this.s);
        sb.append(", rewardType=");
        sb.append(this.t);
        sb.append(", rewardVirtualCurrencyCode=");
        sb.append(this.u);
        sb.append(", rewardVirtualCurrencyAmount=");
        sb.append(this.v);
        sb.append(", rewardEntitlementId=");
        sb.append(this.w);
        sb.append(", rewardFailureReason=");
        return tb2.p(sb, this.x, ')');
    }
}
