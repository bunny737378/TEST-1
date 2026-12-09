package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class xic {
    public final oag a;
    public final Date b;
    public final hn c;
    public final j0 d;

    public xic(oag oagVar, Date date, hn hnVar, j0 j0Var) {
        this.a = oagVar;
        this.b = date;
        this.c = hnVar;
        this.d = j0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xic) {
            xic xicVar = (xic) obj;
            return this.a.equals(xicVar.a) && this.b.equals(xicVar.b) && this.c == xicVar.c && this.d == xicVar.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PurchaseRequest(storeProduct=" + this.a + ", startTime=" + this.b + ", onSuccess=" + this.c + ", onError=" + this.d + ')';
    }
}
