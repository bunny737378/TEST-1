package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h4k {
    public static final g4k Companion = new g4k();
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;

    public /* synthetic */ h4k(int i, Long l, String str, String str2, String str3, String str4, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4k)) {
            return false;
        }
        h4k h4kVar = (h4k) obj;
        return e77.i(this.a, h4kVar.a) && e77.i(this.b, h4kVar.b) && e77.i(this.c, h4kVar.c) && e77.i(this.d, h4kVar.d) && e77.i(this.e, h4kVar.e) && e77.i(this.f, h4kVar.f);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrUserHit(id=", this.a, ", name=", this.b, ", username=");
        tb2.A(sbN, this.c, ", image=", this.d, ", plan=");
        sbN.append(this.e);
        sbN.append(", followers=");
        sbN.append(this.f);
        sbN.append(")");
        return sbN.toString();
    }
}
