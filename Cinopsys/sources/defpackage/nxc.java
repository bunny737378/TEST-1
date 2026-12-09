package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class nxc {
    public final List a;
    public final tdb b;
    public final Integer c;
    public final Double d;
    public final Integer e;
    public final tdb f;
    public final cvc g;
    public final cvc h;

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Multi-variable type inference failed */
    public nxc(List list, tdb tdbVar, Integer num, Double d, Integer num2, tdb tdbVar2) {
        cvc cvcVar;
        Object next;
        String str;
        String str2;
        this.a = list;
        this.b = tdbVar;
        this.c = num;
        this.d = d;
        this.e = num2;
        this.f = tdbVar2;
        cvc cvcVar2 = null;
        cvcVar2 = null;
        if (tdbVar == 0) {
            cvcVar = null;
        } else {
            Map map = !((l2) tdbVar).isEmpty() ? tdbVar : null;
            if (map != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((ntc) next).a != xtc.v);
                ntc ntcVar = (ntc) next;
                xtc xtcVar = xtc.v;
                if (ntcVar != null) {
                    str = ntcVar.c;
                    str2 = ntcVar.h;
                } else {
                    str = null;
                    str2 = null;
                }
                cvcVar = new cvc(xtcVar, str, str2, this.c, map);
            } else {
                cvcVar = null;
            }
        }
        this.g = cvcVar;
        Map map2 = this.f;
        if (map2 != null) {
            Map map3 = !((l2) map2).isEmpty() ? map2 : null;
            if (map3 != null) {
                xtc xtcVar2 = xtc.D;
                Double d2 = this.d;
                cvcVar2 = new cvc(xtcVar2, d2 != null ? p7b.P(d2.doubleValue()) : null, "/10", this.e, map3);
            }
        }
        this.h = cvcVar2;
        if (cvcVar != null) {
            List list2 = this.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((ntc) obj).a != xtc.v) {
                    arrayList.add(obj);
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nxc)) {
            return false;
        }
        nxc nxcVar = (nxc) obj;
        return this.a.equals(nxcVar.a) && e77.i(this.b, nxcVar.b) && e77.i(this.c, nxcVar.c) && e77.i(this.d, nxcVar.d) && e77.i(this.e, nxcVar.e) && e77.i(this.f, nxcVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        tdb tdbVar = this.b;
        int iHashCode2 = (iHashCode + (tdbVar == null ? 0 : tdbVar.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.d;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        tdb tdbVar2 = this.f;
        return iHashCode5 + (tdbVar2 != null ? tdbVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingsSheetModel(chips=");
        sb.append(this.a);
        sb.append(", distribution=");
        sb.append(this.b);
        sb.append(", totalVotes=");
        fk2.x(sb, this.c, ", traktCommunityRating=", this.d, ", traktCommunityVotes=");
        sb.append(this.e);
        sb.append(", traktCommunityDistribution=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
