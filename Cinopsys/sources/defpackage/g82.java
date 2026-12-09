package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g82 {
    public final wh9 a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final String e;
    public final Integer f;
    public final Integer g;

    public g82(wh9 wh9Var, String str, Integer num, Integer num2, String str2, Integer num3, Integer num4) {
        str.getClass();
        this.a = wh9Var;
        this.b = str;
        this.c = num;
        this.d = num2;
        this.e = str2;
        this.f = num3;
        this.g = num4;
    }

    public final String a() {
        return this.b;
    }

    public final Integer b() {
        return this.d;
    }

    public final wh9 c() {
        return this.a;
    }

    public final String d() {
        return this.e;
    }

    public final Integer e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g82)) {
            return false;
        }
        g82 g82Var = (g82) obj;
        return this.a == g82Var.a && e77.i(this.b, g82Var.b) && e77.i(this.c, g82Var.c) && e77.i(this.d, g82Var.d) && e77.i(this.e, g82Var.e) && e77.i(this.f, g82Var.f) && e77.i(this.g, g82Var.g);
    }

    public final Integer f() {
        return this.c;
    }

    public final Integer g() {
        return this.f;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CheckInRequest(mediaType=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", seasonNumber=");
        fk2.y(sb, this.c, ", episodeNumber=", this.d, ", message=");
        b3.v(this.f, this.e, ", tmdbId=", ", runtimeMinutes=", sb);
        return fk2.n(sb, this.g, ")");
    }

    public /* synthetic */ g82(Integer num, Integer num2, String str, String str2) {
        this(wh9.t, str, null, null, str2, num, num2);
    }
}
