package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class t8j {
    public static final s8j Companion = new s8j();
    public static final zj7[] g = {null, null, null, null, null, e77.H(ip7.t, new avi(10))};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Map f;

    public /* synthetic */ t8j(int i, String str, String str2, String str3, String str4, String str5, Map map) {
        if (39 != (i & 39)) {
            n7b.c0(i, 39, r8j.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        this.f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t8j)) {
            return false;
        }
        t8j t8jVar = (t8j) obj;
        return e77.i(this.a, t8jVar.a) && e77.i(this.b, t8jVar.b) && e77.i(this.c, t8jVar.c) && e77.i(this.d, t8jVar.d) && e77.i(this.e, t8jVar.e) && e77.i(this.f, t8jVar.f);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return this.f.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "WebBillingProductResponse(identifier=" + this.a + ", productType=" + this.b + ", title=" + this.c + ", description=" + this.d + ", defaultPurchaseOptionId=" + this.e + ", purchaseOptions=" + this.f + ')';
    }
}
