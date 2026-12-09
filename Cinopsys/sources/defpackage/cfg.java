package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class cfg {
    public static final yeg Companion = new yeg();
    public static final zj7[] r;
    public final Date a;
    public final Date b;
    public final Date c;
    public final kag d;
    public final boolean e;
    public final Date f;
    public final Date g;
    public final Date h;
    public final y0b i;
    public final jcb j;
    public final Date k;
    public final String l;
    public final Date m;
    public final String n;
    public final bfg o;
    public final String p;
    public final String q;

    static {
        neg negVar = new neg((byte) 1);
        ip7 ip7Var = ip7.t;
        r = new zj7[]{null, null, null, null, null, null, null, null, e77.H(ip7Var, negVar), e77.H(ip7Var, new neg((byte) 2)), null, null, null, null, null, null, null};
    }

    public /* synthetic */ cfg(int i, Date date, Date date2, Date date3, kag kagVar, boolean z, Date date4, Date date5, Date date6, y0b y0bVar, jcb jcbVar, Date date7, String str, Date date8, String str2, bfg bfgVar, String str3, String str4) {
        if (537 != (i & 537)) {
            n7b.c0(i, 537, xeg.a.e());
            throw null;
        }
        this.a = date;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = date2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = date3;
        }
        this.d = kagVar;
        this.e = z;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = date4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = date5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = date6;
        }
        if ((i & 256) == 0) {
            this.i = y0b.UNKNOWN;
        } else {
            this.i = y0bVar;
        }
        this.j = jcbVar;
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = date7;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = date8;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str2;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = bfgVar;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str3;
        }
        if ((i & 65536) == 0) {
            this.q = null;
        } else {
            this.q = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cfg)) {
            return false;
        }
        cfg cfgVar = (cfg) obj;
        return e77.i(this.a, cfgVar.a) && e77.i(this.b, cfgVar.b) && e77.i(this.c, cfgVar.c) && this.d == cfgVar.d && this.e == cfgVar.e && e77.i(this.f, cfgVar.f) && e77.i(this.g, cfgVar.g) && e77.i(this.h, cfgVar.h) && this.i == cfgVar.i && this.j == cfgVar.j && e77.i(this.k, cfgVar.k) && e77.i(this.l, cfgVar.l) && e77.i(this.m, cfgVar.m) && e77.i(this.n, cfgVar.n) && e77.i(this.o, cfgVar.o) && e77.i(this.p, cfgVar.p) && e77.i(this.q, cfgVar.q);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Date date = this.b;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.c;
        int iD = tb2.d((this.d.hashCode() + ((iHashCode2 + (date2 == null ? 0 : date2.hashCode())) * 31)) * 31, 31, this.e);
        Date date3 = this.f;
        int iHashCode3 = (iD + (date3 == null ? 0 : date3.hashCode())) * 31;
        Date date4 = this.g;
        int iHashCode4 = (iHashCode3 + (date4 == null ? 0 : date4.hashCode())) * 31;
        Date date5 = this.h;
        int iHashCode5 = (this.j.hashCode() + ((this.i.hashCode() + ((iHashCode4 + (date5 == null ? 0 : date5.hashCode())) * 31)) * 31)) * 31;
        Date date6 = this.k;
        int iHashCode6 = (iHashCode5 + (date6 == null ? 0 : date6.hashCode())) * 31;
        String str = this.l;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Date date7 = this.m;
        int iHashCode8 = (iHashCode7 + (date7 == null ? 0 : date7.hashCode())) * 31;
        String str2 = this.n;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        bfg bfgVar = this.o;
        int iHashCode10 = (iHashCode9 + (bfgVar == null ? 0 : bfgVar.hashCode())) * 31;
        String str3 = this.p;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.q;
        return iHashCode11 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubscriptionInfoResponse(purchaseDate=");
        sb.append(this.a);
        sb.append(", originalPurchaseDate=");
        sb.append(this.b);
        sb.append(", expiresDate=");
        sb.append(this.c);
        sb.append(", store=");
        sb.append(this.d);
        sb.append(", isSandbox=");
        sb.append(this.e);
        sb.append(", unsubscribeDetectedAt=");
        sb.append(this.f);
        sb.append(", billingIssuesDetectedAt=");
        sb.append(this.g);
        sb.append(", gracePeriodExpiresDate=");
        sb.append(this.h);
        sb.append(", ownershipType=");
        sb.append(this.i);
        sb.append(", periodType=");
        sb.append(this.j);
        sb.append(", refundedAt=");
        sb.append(this.k);
        sb.append(", storeTransactionId=");
        sb.append(this.l);
        sb.append(", autoResumeDate=");
        sb.append(this.m);
        sb.append(", displayName=");
        sb.append(this.n);
        sb.append(", price=");
        sb.append(this.o);
        sb.append(", productPlanIdentifier=");
        sb.append(this.p);
        sb.append(", managementURL=");
        return tb2.p(sb, this.q, ')');
    }
}
