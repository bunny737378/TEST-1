package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qh9 {
    public final String a;
    public final wh9 b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final Double h;
    public final boolean i;
    public final Map j;
    public final Integer k;
    public final String l;
    public final String m;
    public final List n;
    public final String o;
    public final String p;
    public final Integer q;

    public /* synthetic */ qh9(String str, wh9 wh9Var, String str2, Integer num, String str3, String str4, String str5, Double d, boolean z, Map map, Integer num2, String str6, String str7, List list, String str8, String str9, Integer num3, int i) {
        this(str, wh9Var, str2, num, str3, str4, str5, d, z, map, (i & 1024) != 0 ? null : num2, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? mp4.q : list, (i & 16384) != 0 ? null : str8, (32768 & i) != 0 ? null : str9, (i & 65536) != 0 ? null : num3);
    }

    public static qh9 a(qh9 qh9Var, String str, String str2, String str3, String str4, int i) {
        String str5 = qh9Var.a;
        wh9 wh9Var = qh9Var.b;
        Integer num = qh9Var.d;
        String str6 = (i & 16) != 0 ? qh9Var.e : str2;
        String str7 = (i & 32) != 0 ? qh9Var.f : str3;
        String str8 = (i & 64) != 0 ? qh9Var.g : str4;
        Double d = qh9Var.h;
        boolean z = qh9Var.i;
        Map map = qh9Var.j;
        Integer num2 = qh9Var.k;
        String str9 = qh9Var.l;
        String str10 = qh9Var.m;
        List list = qh9Var.n;
        String str11 = qh9Var.o;
        String str12 = qh9Var.p;
        Integer num3 = qh9Var.q;
        str5.getClass();
        wh9Var.getClass();
        str.getClass();
        map.getClass();
        list.getClass();
        return new qh9(str5, wh9Var, str, num, str6, str7, str8, d, z, map, num2, str9, str10, list, str11, str12, num3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh9)) {
            return false;
        }
        qh9 qh9Var = (qh9) obj;
        return e77.i(this.a, qh9Var.a) && this.b == qh9Var.b && e77.i(this.c, qh9Var.c) && e77.i(this.d, qh9Var.d) && e77.i(this.e, qh9Var.e) && e77.i(this.f, qh9Var.f) && e77.i(this.g, qh9Var.g) && e77.i(this.h, qh9Var.h) && this.i == qh9Var.i && e77.i(this.j, qh9Var.j) && e77.i(this.k, qh9Var.k) && e77.i(this.l, qh9Var.l) && e77.i(this.m, qh9Var.m) && e77.i(this.n, qh9Var.n) && e77.i(this.o, qh9Var.o) && e77.i(this.p, qh9Var.p) && e77.i(this.q, qh9Var.q);
    }

    public final int hashCode() {
        int iE = bjb.e(fk2.e(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.h;
        int iF = bvc.f(tb2.d((iHashCode4 + (d == null ? 0 : d.hashCode())) * 31, 31, this.i), 31, this.j);
        Integer num2 = this.k;
        int iHashCode5 = (iF + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        int iF2 = bjb.f((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.n);
        String str6 = this.o;
        int iHashCode7 = (iF2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.p;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num3 = this.q;
        return iHashCode8 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSummary(backendId=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", title=");
        b3.v(this.d, this.c, ", year=", ", overview=", sb);
        tb2.A(sb, this.e, ", posterUrl=", this.f, ", fanartUrl=");
        fk2.z(sb, this.g, ", rating=", this.h, ", isAnime=");
        sb.append(this.i);
        sb.append(", externalIds=");
        sb.append(this.j);
        sb.append(", runtime=");
        fk2.v(this.k, ", certification=", this.l, ", released=", sb);
        b3.x(sb, this.m, ", genres=", this.n, ", network=");
        tb2.A(sb, this.o, ", status=", this.p, ", totalEpisodes=");
        return fk2.n(sb, this.q, ")");
    }

    public qh9(String str, wh9 wh9Var, String str2, Integer num, String str3, String str4, String str5, Double d, boolean z, Map map, Integer num2, String str6, String str7, List list, String str8, String str9, Integer num3) {
        str.getClass();
        wh9Var.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = wh9Var;
        this.c = str2;
        this.d = num;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = d;
        this.i = z;
        this.j = map;
        this.k = num2;
        this.l = str6;
        this.m = str7;
        this.n = list;
        this.o = str8;
        this.p = str9;
        this.q = num3;
    }
}
