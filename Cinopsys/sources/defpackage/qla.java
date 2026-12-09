package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class qla {
    public final ila a;
    public final Map b;
    public final mla c;
    public final nla d;

    public qla(ola olaVar) {
        ila ilaVar = olaVar.a;
        Map map = olaVar.b;
        mla mlaVar = olaVar.c;
        nla nlaVar = olaVar.d;
        this.a = ilaVar;
        this.b = map;
        this.c = mlaVar;
        this.d = nlaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qla)) {
            return false;
        }
        qla qlaVar = (qla) obj;
        return e77.i(this.a, qlaVar.a) && this.b.equals(qlaVar.b) && e77.i(this.c, qlaVar.c) && e77.i(this.d, qlaVar.d);
    }

    public final int hashCode() {
        ila ilaVar = this.a;
        int iF = bvc.f((ilaVar == null ? 0 : ilaVar.hashCode()) * 31, 31, this.b);
        mla mlaVar = this.c;
        int iHashCode = (iF + (mlaVar == null ? 0 : mlaVar.hashCode())) * 31;
        nla nlaVar = this.d;
        return iHashCode + (nlaVar != null ? nlaVar.hashCode() : 0);
    }

    public final String toString() {
        return "OfferingsComparableData(current=" + this.a + ", all=" + this.b + ", placements=" + this.c + ", targeting=" + this.d + ')';
    }
}
