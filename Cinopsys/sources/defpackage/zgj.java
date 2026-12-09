package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zgj {
    public static final ygj Companion = new ygj();
    public static final zj7[] o = {null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new avi(19))};
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final String g;
    public final Long h;
    public final Long i;
    public final Integer j;
    public final buj k;
    public final r2k l;
    public final r2k m;
    public final List n;

    public /* synthetic */ zgj(int i, Long l, String str, String str2, String str3, String str4, Integer num, String str5, Long l2, Long l3, Integer num2, buj bujVar, r2k r2kVar, r2k r2kVar2, List list) {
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
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = l2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = l3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = bujVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = r2kVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = r2kVar2;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zgj)) {
            return false;
        }
        zgj zgjVar = (zgj) obj;
        return e77.i(this.a, zgjVar.a) && e77.i(this.b, zgjVar.b) && e77.i(this.c, zgjVar.c) && e77.i(this.d, zgjVar.d) && e77.i(this.e, zgjVar.e) && e77.i(this.f, zgjVar.f) && e77.i(this.g, zgjVar.g) && e77.i(this.h, zgjVar.h) && e77.i(this.i, zgjVar.i) && e77.i(this.j, zgjVar.j) && e77.i(this.k, zgjVar.k) && e77.i(this.l, zgjVar.l) && e77.i(this.m, zgjVar.m) && e77.i(this.n, zgjVar.n);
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
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l2 = this.h;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.i;
        int iHashCode9 = (iHashCode8 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num2 = this.j;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        buj bujVar = this.k;
        int iHashCode11 = (iHashCode10 + (bujVar == null ? 0 : bujVar.hashCode())) * 31;
        r2k r2kVar = this.l;
        int iHashCode12 = (iHashCode11 + (r2kVar == null ? 0 : r2kVar.hashCode())) * 31;
        r2k r2kVar2 = this.m;
        int iHashCode13 = (iHashCode12 + (r2kVar2 == null ? 0 : r2kVar2.hashCode())) * 31;
        List list = this.n;
        return iHashCode13 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrCredit(id=", this.a, ", type=", this.b, ", department=");
        tb2.A(sbN, this.c, ", character=", this.d, ", job=");
        b3.v(this.f, this.e, ", order=", ", target=", sbN);
        sbN.append(this.g);
        sbN.append(", mediaId=");
        sbN.append(this.h);
        sbN.append(", personId=");
        sbN.append(this.i);
        sbN.append(", episodeCount=");
        sbN.append(this.j);
        sbN.append(", person=");
        sbN.append(this.k);
        sbN.append(", movie=");
        sbN.append(this.l);
        sbN.append(", show=");
        sbN.append(this.m);
        sbN.append(", jobs=");
        sbN.append(this.n);
        sbN.append(")");
        return sbN.toString();
    }
}
