package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gfg {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;

    public gfg(long j, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gfg)) {
            return false;
        }
        gfg gfgVar = (gfg) obj;
        return e77.i(this.a, gfgVar.a) && e77.i(this.b, gfgVar.b) && e77.i(this.c, gfgVar.c) && this.d == gfgVar.d && e77.i(this.e, gfgVar.e);
    }

    public final int hashCode() {
        return bjb.e(bjb.d(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SubscriptionProduct(productId=", this.a, ", name=", this.b, ", formattedPrice=");
        sbT.append(this.c);
        sbT.append(", priceMicros=");
        sbT.append(this.d);
        return bjb.t(sbT, ", billingPeriod=", this.e, ", offerToken=)");
    }
}
