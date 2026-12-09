package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hu8 {
    public static final gu8 Companion = new gu8();
    public final String a;
    public final String b;
    public final zs8 c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final Integer j;
    public final Integer k;
    public final Double l;

    public /* synthetic */ hu8(int i, String str, String str2, zs8 zs8Var, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Double d) {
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
            this.c = zs8Var;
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
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num4;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num5;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = d;
        }
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu8)) {
            return false;
        }
        hu8 hu8Var = (hu8) obj;
        return e77.i(this.a, hu8Var.a) && e77.i(this.b, hu8Var.b) && e77.i(this.c, hu8Var.c) && e77.i(this.d, hu8Var.d) && e77.i(this.e, hu8Var.e) && e77.i(this.f, hu8Var.f) && e77.i(this.g, hu8Var.g) && e77.i(this.h, hu8Var.h) && e77.i(this.i, hu8Var.i) && e77.i(this.j, hu8Var.j) && e77.i(this.k, hu8Var.k) && e77.i(this.l, hu8Var.l);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        zs8 zs8Var = this.c;
        int iHashCode3 = (iHashCode2 + (zs8Var == null ? 0 : zs8Var.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.j;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.k;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Double d = this.l;
        return iHashCode11 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MdblistJournalRow(category=", this.a, ", itemType=", this.b, ", ids=");
        sbT.append(this.c);
        sbT.append(", status=");
        sbT.append(this.d);
        sbT.append(", actionAt=");
        tb2.A(sbT, this.e, ", valueAt=", this.f, ", season=");
        fk2.y(sbT, this.g, ", episode=", this.h, ", episodeTmdbId=");
        fk2.y(sbT, this.i, ", episodeTvdbId=", this.j, ", rating=");
        sbT.append(this.k);
        sbT.append(", ratingPrecise=");
        sbT.append(this.l);
        sbT.append(")");
        return sbT.toString();
    }
}
