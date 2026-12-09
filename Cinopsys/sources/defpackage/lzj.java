package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lzj {
    public static final kzj Companion = new kzj();
    public static final zj7[] k = {null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new avi(29))};
    public final String a;
    public final Long b;
    public final Long c;
    public final Integer d;
    public final vkj e;
    public final String f;
    public final String g;
    public final String h;
    public final Integer i;
    public final List j;

    public /* synthetic */ lzj(int i, String str, Long l, Long l2, Integer num, vkj vkjVar, String str2, String str3, String str4, Integer num2, List list) {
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
            this.c = l2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = vkjVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = list;
        }
    }

    public static lzj a(lzj lzjVar, Long l) {
        Long l2 = lzjVar.b;
        Integer num = lzjVar.d;
        vkj vkjVar = lzjVar.e;
        String str = lzjVar.f;
        String str2 = lzjVar.g;
        String str3 = lzjVar.h;
        Integer num2 = lzjVar.i;
        List list = lzjVar.j;
        lzjVar.getClass();
        return new lzj("season", l2, l, num, vkjVar, str, str2, str3, num2, list);
    }

    public final String b() {
        return this.f;
    }

    public final List c() {
        return this.j;
    }

    public final Long d() {
        return this.b;
    }

    public final vkj e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lzj)) {
            return false;
        }
        lzj lzjVar = (lzj) obj;
        return e77.i(this.a, lzjVar.a) && e77.i(this.b, lzjVar.b) && e77.i(this.c, lzjVar.c) && e77.i(this.d, lzjVar.d) && e77.i(this.e, lzjVar.e) && e77.i(this.f, lzjVar.f) && e77.i(this.g, lzjVar.g) && e77.i(this.h, lzjVar.h) && e77.i(this.i, lzjVar.i) && e77.i(this.j, lzjVar.j);
    }

    public final Long f() {
        return this.c;
    }

    public final Integer g() {
        return this.d;
    }

    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        vkj vkjVar = this.e;
        int iHashCode5 = (iHashCode4 + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List list = this.j;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrSeason(type=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", mediaId=");
        sb.append(this.c);
        sb.append(", number=");
        sb.append(this.d);
        sb.append(", ids=");
        sb.append(this.e);
        sb.append(", airDate=");
        sb.append(this.f);
        sb.append(", title=");
        tb2.A(sb, this.g, ", posterPath=", this.h, ", episodeCount=");
        sb.append(this.i);
        sb.append(", episodes=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }

    public lzj(String str, Long l, Long l2, Integer num, vkj vkjVar, String str2, String str3, String str4, Integer num2, List list) {
        this.a = str;
        this.b = l;
        this.c = l2;
        this.d = num;
        this.e = vkjVar;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = num2;
        this.j = list;
    }
}
