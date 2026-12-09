package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d0e {
    public final int a;
    public final Integer b;
    public final String c;
    public final String d;
    public final Integer e;
    public final ea8 f;
    public final List g;
    public final String h;
    public final Double i;
    public final String j;
    public final String k;

    public /* synthetic */ d0e(int i, int i2, ea8 ea8Var, Double d, Integer num, Integer num2, String str, String str2, String str3, String str4) {
        this(i, num, str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : num2, (i2 & 32) != 0 ? null : ea8Var, null, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? null : d, (i2 & 512) != 0 ? null : str4, null);
    }

    public static d0e a(d0e d0eVar, Integer num, ea8 ea8Var, List list, int i) {
        int i2 = d0eVar.a;
        Integer num2 = d0eVar.b;
        String str = d0eVar.c;
        String str2 = d0eVar.d;
        if ((i & 16) != 0) {
            num = d0eVar.e;
        }
        Integer num3 = num;
        if ((i & 32) != 0) {
            ea8Var = d0eVar.f;
        }
        ea8 ea8Var2 = ea8Var;
        if ((i & 64) != 0) {
            list = d0eVar.g;
        }
        return new d0e(i2, num2, str, str2, num3, ea8Var2, list, d0eVar.h, d0eVar.i, d0eVar.j, d0eVar.k);
    }

    public final Integer b() {
        return this.e;
    }

    public final String c() {
        return this.h;
    }

    public final Integer d() {
        return this.b;
    }

    public final List e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0e)) {
            return false;
        }
        d0e d0eVar = (d0e) obj;
        return this.a == d0eVar.a && e77.i(this.b, d0eVar.b) && e77.i(this.c, d0eVar.c) && e77.i(this.d, d0eVar.d) && e77.i(this.e, d0eVar.e) && e77.i(this.f, d0eVar.f) && e77.i(this.g, d0eVar.g) && e77.i(this.h, d0eVar.h) && e77.i(this.i, d0eVar.i) && e77.i(this.j, d0eVar.j) && e77.i(this.k, d0eVar.k);
    }

    public final ea8 f() {
        return this.f;
    }

    public final String g() {
        return this.c;
    }

    public final int h() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ea8 ea8Var = this.f;
        int iHashCode6 = (iHashCode5 + (ea8Var == null ? 0 : ea8Var.q.hashCode())) * 31;
        List list = this.g;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.i;
        int iHashCode9 = (iHashCode8 + (d == null ? 0 : d.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        return iHashCode10 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeasonSummary(seasonNumber=");
        sb.append(this.a);
        sb.append(", episodeCount=");
        sb.append(this.b);
        sb.append(", posterUrl=");
        tb2.A(sb, this.c, ", title=", this.d, ", airedEpisodes=");
        sb.append(this.e);
        sb.append(", firstAired=");
        sb.append(this.f);
        sb.append(", episodes=");
        sb.append(this.g);
        sb.append(", backendId=");
        sb.append(this.h);
        sb.append(", rating=");
        sb.append(this.i);
        sb.append(", overview=");
        sb.append(this.j);
        sb.append(", backdropUrl=");
        return tb2.q(sb, this.k, ")");
    }

    public d0e(int i, Integer num, String str, String str2, Integer num2, ea8 ea8Var, List list, String str3, Double d, String str4, String str5) {
        this.a = i;
        this.b = num;
        this.c = str;
        this.d = str2;
        this.e = num2;
        this.f = ea8Var;
        this.g = list;
        this.h = str3;
        this.i = d;
        this.j = str4;
        this.k = str5;
    }
}
