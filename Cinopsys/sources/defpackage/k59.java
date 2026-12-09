package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k59 {
    public final int a;
    public final Integer b;
    public final String c;
    public final String d;
    public final Integer e;
    public final Double f;
    public final String g;
    public final String h;
    public final boolean i;

    public k59(int i, Integer num, String str, String str2, Integer num2, Double d, String str3, String str4, boolean z) {
        this.a = i;
        this.b = num;
        this.c = str;
        this.d = str2;
        this.e = num2;
        this.f = d;
        this.g = str3;
        this.h = str4;
        this.i = z;
    }

    public final int a() {
        return this.a;
    }

    public final String b() {
        return this.g;
    }

    public final boolean c() {
        return this.i;
    }

    public final String d() {
        return this.d;
    }

    public final Double e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k59)) {
            return false;
        }
        k59 k59Var = (k59) obj;
        return this.a == k59Var.a && e77.i(this.b, k59Var.b) && e77.i(this.c, k59Var.c) && e77.i(this.d, k59Var.d) && e77.i(this.e, k59Var.e) && e77.i(this.f, k59Var.f) && e77.i(this.g, k59Var.g) && e77.i(this.h, k59Var.h) && this.i == k59Var.i;
    }

    public final Integer f() {
        return this.e;
    }

    public final String g() {
        return this.h;
    }

    public final String h() {
        return this.c;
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
        Double d = this.f;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        return Boolean.hashCode(this.i) + ((iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final Integer i() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeasonEpisodeRow(episodeNumber=");
        sb.append(this.a);
        sb.append(", tmdbId=");
        sb.append(this.b);
        sb.append(", title=");
        tb2.A(sb, this.c, ", firstAired=", this.d, ", runtime=");
        fk2.x(sb, this.e, ", rating=", this.f, ", episodeType=");
        tb2.A(sb, this.g, ", stillUrl=", this.h, ", episodeTypeFromTmdb=");
        return lra.r(sb, this.i, ")");
    }

    public /* synthetic */ k59(int i, Integer num, String str, String str2, Integer num2, Double d, String str3, String str4) {
        this(i, num, str, str2, num2, d, str3, str4, false);
    }
}
