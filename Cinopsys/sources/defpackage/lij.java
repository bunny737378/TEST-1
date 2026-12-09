package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lij {
    public static final kij Companion = new kij();
    public final String a;
    public final Long b;
    public final Long c;
    public final vkj d;
    public final String e;
    public final Integer f;
    public final Integer g;
    public final Integer h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final dfj m;

    public /* synthetic */ lij(int i, String str, Long l, Long l2, vkj vkjVar, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, dfj dfjVar) {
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
            this.d = vkjVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num3;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str4;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str5;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str6;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = dfjVar;
        }
    }

    public static lij a(lij lijVar, Long l, Integer num) {
        Long l2 = lijVar.b;
        vkj vkjVar = lijVar.d;
        String str = lijVar.e;
        Integer num2 = lijVar.g;
        Integer num3 = lijVar.h;
        String str2 = lijVar.i;
        String str3 = lijVar.j;
        String str4 = lijVar.k;
        String str5 = lijVar.l;
        dfj dfjVar = lijVar.m;
        lijVar.getClass();
        return new lij("episode", l2, l, vkjVar, str, num, num2, num3, str2, str3, str4, str5, dfjVar);
    }

    public final String b() {
        return this.i;
    }

    public final String c() {
        return this.j;
    }

    public final dfj d() {
        return this.m;
    }

    public final Long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lij)) {
            return false;
        }
        lij lijVar = (lij) obj;
        return e77.i(this.a, lijVar.a) && e77.i(this.b, lijVar.b) && e77.i(this.c, lijVar.c) && e77.i(this.d, lijVar.d) && e77.i(this.e, lijVar.e) && e77.i(this.f, lijVar.f) && e77.i(this.g, lijVar.g) && e77.i(this.h, lijVar.h) && e77.i(this.i, lijVar.i) && e77.i(this.j, lijVar.j) && e77.i(this.k, lijVar.k) && e77.i(this.l, lijVar.l) && e77.i(this.m, lijVar.m);
    }

    public final vkj f() {
        return this.d;
    }

    public final Long g() {
        return this.c;
    }

    public final String h() {
        return this.l;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        vkj vkjVar = this.d;
        int iHashCode4 = (iHashCode3 + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.h;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        dfj dfjVar = this.m;
        return iHashCode12 + (dfjVar != null ? dfjVar.hashCode() : 0);
    }

    public final Integer i() {
        return this.g;
    }

    public final Integer j() {
        return this.h;
    }

    public final Integer k() {
        return this.f;
    }

    public final String l() {
        return this.k;
    }

    public final String m() {
        return this.e;
    }

    public final String n() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrEpisode(type=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", mediaId=");
        sb.append(this.c);
        sb.append(", ids=");
        sb.append(this.d);
        sb.append(", title=");
        b3.v(this.f, this.e, ", seasonNumber=", ", number=", sb);
        fk2.y(sb, this.g, ", runtime=", this.h, ", airDate=");
        tb2.A(sb, this.i, ", airDatetime=", this.j, ", stillPath=");
        tb2.A(sb, this.k, ", milestone=", this.l, ", communityRating=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }

    public lij(String str, Long l, Long l2, vkj vkjVar, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6, dfj dfjVar) {
        this.a = str;
        this.b = l;
        this.c = l2;
        this.d = vkjVar;
        this.e = str2;
        this.f = num;
        this.g = num2;
        this.h = num3;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = str6;
        this.m = dfjVar;
    }
}
