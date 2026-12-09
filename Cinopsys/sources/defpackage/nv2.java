package defpackage;

import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class nv2 {
    public final ds4 a;
    public final Map b;
    public final Map c;
    public final int d;
    public final Date e;
    public final String f;
    public final Date g;

    public nv2(pl3 pl3Var) {
        ds4 ds4Var = pl3Var.q;
        Map map = pl3Var.t;
        Map map2 = pl3Var.u;
        int i = pl3Var.w;
        Date date = pl3Var.x;
        String str = pl3Var.y;
        Date date2 = pl3Var.A;
        ds4Var.getClass();
        date.getClass();
        str.getClass();
        this.a = ds4Var;
        this.b = map;
        this.c = map2;
        this.d = i;
        this.e = date;
        this.f = str;
        this.g = date2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nv2)) {
            return false;
        }
        nv2 nv2Var = (nv2) obj;
        return e77.i(this.a, nv2Var.a) && this.b.equals(nv2Var.b) && this.c.equals(nv2Var.c) && this.d == nv2Var.d && e77.i(this.e, nv2Var.e) && e77.i(this.f, nv2Var.f) && e77.i(this.g, nv2Var.g);
    }

    public final int hashCode() {
        int iE = bjb.e((this.e.hashCode() + bjb.b(this.d, bvc.f(bvc.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31)) * 31, 31, this.f);
        Date date = this.g;
        return iE + (date == null ? 0 : date.hashCode());
    }

    public final String toString() {
        return "ComparableData(entitlements=" + this.a + ", allExpirationDatesByProduct=" + this.b + ", allPurchaseDatesByProduct=" + this.c + ", schemaVersion=" + this.d + ", firstSeen=" + this.e + ", originalAppUserId=" + this.f + ", originalPurchaseDate=" + this.g + ')';
    }
}
