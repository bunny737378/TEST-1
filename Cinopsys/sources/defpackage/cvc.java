package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class cvc {
    public final xtc a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Map e;

    public cvc(xtc xtcVar, String str, String str2, Integer num, Map map) {
        this.a = xtcVar;
        this.b = str;
        this.c = str2;
        this.d = num;
        this.e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cvc)) {
            return false;
        }
        cvc cvcVar = (cvc) obj;
        return this.a == cvcVar.a && e77.i(this.b, cvcVar.b) && e77.i(this.c, cvcVar.c) && e77.i(this.d, cvcVar.d) && this.e.equals(cvcVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        return this.e.hashCode() + ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingsCard(source=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", scale=");
        b3.v(this.d, this.c, ", votes=", ", distribution=", sb);
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
