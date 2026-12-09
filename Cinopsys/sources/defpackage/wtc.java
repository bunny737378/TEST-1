package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wtc {
    public final xtc a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;
    public final Integer f;
    public final String g;
    public final boolean h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;

    public wtc(xtc xtcVar, String str, String str2, long j, int i, Integer num, String str3, boolean z, String str4, String str5, String str6, boolean z2) {
        this.a = xtcVar;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = i;
        this.f = num;
        this.g = str3;
        this.h = z;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wtc)) {
            return false;
        }
        wtc wtcVar = (wtc) obj;
        return this.a == wtcVar.a && this.b.equals(wtcVar.b) && this.c.equals(wtcVar.c) && ili.a(this.d, wtcVar.d) && this.e == wtcVar.e && e77.i(this.f, wtcVar.f) && e77.i(this.g, wtcVar.g) && this.h == wtcVar.h && e77.i(this.i, wtcVar.i) && e77.i(this.j, wtcVar.j) && e77.i(this.k, wtcVar.k) && this.l == wtcVar.l;
    }

    public final int hashCode() {
        int iB = bjb.b(this.e, bjb.d(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31);
        Integer num = this.f;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.g;
        int iD = tb2.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.h);
        String str2 = this.i;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        return Boolean.hashCode(this.l) + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strI = wl2.i(this.d);
        StringBuilder sb = new StringBuilder("RatingSource(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", value=");
        tb2.A(sb, this.c, ", color=", strI, ", iconRes=");
        sb.append(this.e);
        sb.append(", votes=");
        sb.append(this.f);
        sb.append(", url=");
        bvc.x(this.g, ", monochromeIcon=", ", qualifier=", sb, this.h);
        tb2.A(sb, this.i, ", statusLabel=", this.j, ", scale=");
        sb.append(this.k);
        sb.append(", isLinkOnly=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
