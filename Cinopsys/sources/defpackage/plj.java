package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class plj {
    public static final olj Companion = new olj();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;
    public final vkj g;
    public final Long h;
    public final Long i;
    public final Integer j;
    public final Integer k;
    public final String l;
    public final String m;
    public final Boolean n;
    public final Double o;
    public final slj p;

    public /* synthetic */ plj(int i, String str, String str2, String str3, String str4, String str5, Long l, vkj vkjVar, Long l2, Long l3, Integer num, Integer num2, String str6, String str7, Boolean bool, Double d, slj sljVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = vkjVar;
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
            this.j = num;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num2;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str6;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str7;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = bool;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = d;
        }
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = sljVar;
        }
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final Long d() {
        return this.f;
    }

    public final vkj e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof plj)) {
            return false;
        }
        plj pljVar = (plj) obj;
        return e77.i(this.a, pljVar.a) && e77.i(this.b, pljVar.b) && e77.i(this.c, pljVar.c) && e77.i(this.d, pljVar.d) && e77.i(this.e, pljVar.e) && e77.i(this.f, pljVar.f) && e77.i(this.g, pljVar.g) && e77.i(this.h, pljVar.h) && e77.i(this.i, pljVar.i) && e77.i(this.j, pljVar.j) && e77.i(this.k, pljVar.k) && e77.i(this.l, pljVar.l) && e77.i(this.m, pljVar.m) && e77.i(this.n, pljVar.n) && e77.i(this.o, pljVar.o) && e77.i(this.p, pljVar.p);
    }

    public final Long f() {
        return this.h;
    }

    public final slj g() {
        return this.p;
    }

    public final Integer h() {
        return this.k;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.f;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        vkj vkjVar = this.g;
        int iHashCode7 = (iHashCode6 + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        Long l2 = this.h;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.i;
        int iHashCode9 = (iHashCode8 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.k;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.m;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.n;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d = this.o;
        int iHashCode15 = (iHashCode14 + (d == null ? 0 : d.hashCode())) * 31;
        slj sljVar = this.p;
        return iHashCode15 + (sljVar != null ? sljVar.hashCode() : 0);
    }

    public final String i() {
        return this.l;
    }

    public final Double j() {
        return this.o;
    }

    public final Long k() {
        return this.i;
    }

    public final Integer l() {
        return this.j;
    }

    public final String m() {
        return this.c;
    }

    public final String n() {
        return this.e;
    }

    public final String o() {
        return this.m;
    }

    public final Boolean p() {
        return this.n;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("WetrakrJournalEntry(entryId=", this.a, ", category=", this.b, ", status=");
        tb2.A(sbT, this.c, ", actionAt=", this.d, ", type=");
        sbT.append(this.e);
        sbT.append(", id=");
        sbT.append(this.f);
        sbT.append(", ids=");
        sbT.append(this.g);
        sbT.append(", mediaId=");
        sbT.append(this.h);
        sbT.append(", seasonId=");
        sbT.append(this.i);
        sbT.append(", seasonNumber=");
        sbT.append(this.j);
        sbT.append(", number=");
        fk2.v(this.k, ", playId=", this.l, ", watchedAt=", sbT);
        sbT.append(this.m);
        sbT.append(", watchedAtUnknown=");
        sbT.append(this.n);
        sbT.append(", rating=");
        sbT.append(this.o);
        sbT.append(", note=");
        sbT.append(this.p);
        sbT.append(")");
        return sbT.toString();
    }
}
