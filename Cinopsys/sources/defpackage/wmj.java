package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wmj {
    public static final vmj Companion = new vmj();
    public final String a;
    public final Long b;
    public final vkj c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final Integer h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final Integer o;
    public final unj p;
    public final unj q;
    public final String r;
    public final Long s;
    public final String t;

    public /* synthetic */ wmj(int i, String str, Long l, vkj vkjVar, String str2, String str3, String str4, Integer num, Integer num2, String str5, String str6, String str7, String str8, String str9, String str10, Integer num3, unj unjVar, unj unjVar2, String str11, Long l2, String str12) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = vkjVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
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
            this.i = str5;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str8;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str9;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str10;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = num3;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = unjVar;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = unjVar2;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = str11;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = l2;
        }
        if ((i & 524288) == 0) {
            this.t = null;
        } else {
            this.t = str12;
        }
    }

    public final unj a() {
        return this.q;
    }

    public final String b() {
        return this.i;
    }

    public final String c() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wmj)) {
            return false;
        }
        wmj wmjVar = (wmj) obj;
        return e77.i(this.a, wmjVar.a) && e77.i(this.b, wmjVar.b) && e77.i(this.c, wmjVar.c) && e77.i(this.d, wmjVar.d) && e77.i(this.e, wmjVar.e) && e77.i(this.f, wmjVar.f) && e77.i(this.g, wmjVar.g) && e77.i(this.h, wmjVar.h) && e77.i(this.i, wmjVar.i) && e77.i(this.j, wmjVar.j) && e77.i(this.k, wmjVar.k) && e77.i(this.l, wmjVar.l) && e77.i(this.m, wmjVar.m) && e77.i(this.n, wmjVar.n) && e77.i(this.o, wmjVar.o) && e77.i(this.p, wmjVar.p) && e77.i(this.q, wmjVar.q) && e77.i(this.r, wmjVar.r) && e77.i(this.s, wmjVar.s) && e77.i(this.t, wmjVar.t);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        vkj vkjVar = this.c;
        int iHashCode3 = (iHashCode2 + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.l;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.m;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.n;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num3 = this.o;
        int iHashCode15 = (iHashCode14 + (num3 == null ? 0 : num3.hashCode())) * 31;
        unj unjVar = this.p;
        int iHashCode16 = (iHashCode15 + (unjVar == null ? 0 : unjVar.hashCode())) * 31;
        unj unjVar2 = this.q;
        int iHashCode17 = (iHashCode16 + (unjVar2 == null ? 0 : unjVar2.hashCode())) * 31;
        String str11 = this.r;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Long l2 = this.s;
        int iHashCode19 = (iHashCode18 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str12 = this.t;
        return iHashCode19 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrListItem(type=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", ids=");
        sb.append(this.c);
        sb.append(", title=");
        sb.append(this.d);
        sb.append(", name=");
        tb2.A(sb, this.e, ", overview=", this.f, ", number=");
        fk2.y(sb, this.g, ", seasonNumber=", this.h, ", posterPath=");
        tb2.A(sb, this.i, ", stillPath=", this.j, ", profilePath=");
        tb2.A(sb, this.k, ", releaseDate=", this.l, ", firstAirDate=");
        tb2.A(sb, this.m, ", airDate=", this.n, ", runtime=");
        sb.append(this.o);
        sb.append(", show=");
        sb.append(this.p);
        sb.append(", media=");
        sb.append(this.q);
        sb.append(", listItemId=");
        sb.append(this.r);
        sb.append(", listItemRank=");
        sb.append(this.s);
        sb.append(", listItemCreatedAt=");
        sb.append(this.t);
        sb.append(")");
        return sb.toString();
    }
}
