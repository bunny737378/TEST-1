package defpackage;

import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ljc {
    public final String a;
    public final String b;
    public final wag c;
    public final List d;
    public final Date e;
    public final boolean f;
    public final jcb g;

    public ljc(String str, String str2, wag wagVar, List list, Date date, boolean z, jcb jcbVar) {
        str.getClass();
        jcbVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = wagVar;
        this.d = list;
        this.e = date;
        this.f = z;
        this.g = jcbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ljc)) {
            return false;
        }
        ljc ljcVar = (ljc) obj;
        return e77.i(this.a, ljcVar.a) && e77.i(this.b, ljcVar.b) && this.c.equals(ljcVar.c) && this.d.equals(ljcVar.d) && e77.i(this.e, ljcVar.e) && this.f == ljcVar.f && this.g == ljcVar.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iF = bjb.f((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.d);
        Date date = this.e;
        return this.g.hashCode() + tb2.d((iF + (date != null ? date.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        return "PurchasedProduct(productIdentifier=" + this.a + ", basePlanId=" + this.b + ", storeTransaction=" + this.c + ", entitlements=" + this.d + ", expiresDate=" + this.e + ", isSynced=" + this.f + ", periodType=" + this.g + ')';
    }
}
