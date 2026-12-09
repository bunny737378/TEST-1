package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ntc {
    public final xtc a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;

    public ntc(xtc xtcVar, String str, String str2, Integer num, String str3, String str4, String str5, String str6, boolean z, int i) {
        num = (i & 8) != 0 ? null : num;
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        str5 = (i & 64) != 0 ? null : str5;
        str6 = (i & 128) != 0 ? null : str6;
        z = (i & 256) != 0 ? false : z;
        this.a = xtcVar;
        this.b = str;
        this.c = str2;
        this.d = num;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ntc)) {
            return false;
        }
        ntc ntcVar = (ntc) obj;
        return this.a == ntcVar.a && this.b.equals(ntcVar.b) && this.c.equals(ntcVar.c) && e77.i(this.d, ntcVar.d) && e77.i(this.e, ntcVar.e) && e77.i(this.f, ntcVar.f) && e77.i(this.g, ntcVar.g) && e77.i(this.h, ntcVar.h) && this.i == ntcVar.i;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        return Boolean.hashCode(this.i) + ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingChip(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", value=");
        b3.v(this.d, this.c, ", votes=", ", url=", sb);
        tb2.A(sb, this.e, ", qualifier=", this.f, ", statusLabel=");
        tb2.A(sb, this.g, ", scale=", this.h, ", isLinkOnly=");
        return lra.r(sb, this.i, ")");
    }
}
