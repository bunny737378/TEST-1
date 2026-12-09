package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ov4 {
    public final int a;
    public final int b;
    public final String c;
    public final Integer d;
    public final String e;
    public final Integer f;

    public ov4(int i, int i2, String str, Integer num, String str2, Integer num2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = num;
        this.e = str2;
        this.f = num2;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final Integer c() {
        return this.f;
    }

    public final int d() {
        return this.a;
    }

    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov4)) {
            return false;
        }
        ov4 ov4Var = (ov4) obj;
        return this.a == ov4Var.a && this.b == ov4Var.b && e77.i(this.c, ov4Var.c) && e77.i(this.d, ov4Var.d) && e77.i(this.e, ov4Var.e) && e77.i(this.f, ov4Var.f);
    }

    public final Integer f() {
        return this.d;
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "EpisodeForPlaceholder(seasonNumber=", ", episodeNumber=", ", backendId=");
        b3.v(this.d, this.c, ", tmdbId=", ", title=", sbS);
        sbS.append(this.e);
        sbS.append(", runtime=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
