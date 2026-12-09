package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mjj {
    public static final ljj Companion = new ljj();
    public final String a;
    public final String b;
    public final w4k c;
    public final String d;
    public final String e;
    public final Long f;
    public final String g;
    public final Double h;
    public final Long i;
    public final String j;
    public final vkj k;
    public final String l;
    public final String m;
    public final Integer n;
    public final Integer o;

    public /* synthetic */ mjj(int i, String str, String str2, w4k w4kVar, String str3, String str4, Long l, String str5, Double d, Long l2, String str6, vkj vkjVar, String str7, String str8, Integer num, Integer num2) {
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
            this.c = w4kVar;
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
            this.f = l;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = d;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = l2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = vkjVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str7;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str8;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = num;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mjj)) {
            return false;
        }
        mjj mjjVar = (mjj) obj;
        return e77.i(this.a, mjjVar.a) && e77.i(this.b, mjjVar.b) && e77.i(this.c, mjjVar.c) && e77.i(this.d, mjjVar.d) && e77.i(this.e, mjjVar.e) && e77.i(this.f, mjjVar.f) && e77.i(this.g, mjjVar.g) && e77.i(this.h, mjjVar.h) && e77.i(this.i, mjjVar.i) && e77.i(this.j, mjjVar.j) && e77.i(this.k, mjjVar.k) && e77.i(this.l, mjjVar.l) && e77.i(this.m, mjjVar.m) && e77.i(this.n, mjjVar.n) && e77.i(this.o, mjjVar.o);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        w4k w4kVar = this.c;
        int iHashCode3 = (iHashCode2 + (w4kVar == null ? 0 : w4kVar.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.f;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d = this.h;
        int iHashCode8 = (iHashCode7 + (d == null ? 0 : d.hashCode())) * 31;
        Long l2 = this.i;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        vkj vkjVar = this.k;
        int iHashCode11 = (iHashCode10 + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        String str7 = this.l;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.m;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.n;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.o;
        return iHashCode14 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("WetrakrFeedItem(type=", this.a, ", at=", this.b, ", user=");
        sbT.append(this.c);
        sbT.append(", title=");
        sbT.append(this.d);
        sbT.append(", subtitle=");
        sbT.append(this.e);
        sbT.append(", mediaId=");
        sbT.append(this.f);
        sbT.append(", target=");
        fk2.z(sbT, this.g, ", rating=", this.h, ", listId=");
        sbT.append(this.i);
        sbT.append(", id=");
        sbT.append(this.j);
        sbT.append(", ids=");
        sbT.append(this.k);
        sbT.append(", posterPath=");
        sbT.append(this.l);
        sbT.append(", stillPath=");
        b3.v(this.n, this.m, ", seasonNumber=", ", number=", sbT);
        return fk2.n(sbT, this.o, ")");
    }
}
