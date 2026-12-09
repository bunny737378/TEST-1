package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gpc {
    public final wh9 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final String j;
    public final Integer k;

    public gpc(wh9 wh9Var, String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, Integer num4, String str5, Integer num5, int i) {
        str4 = (i & 16) != 0 ? null : str4;
        num = (i & 32) != 0 ? null : num;
        num2 = (i & 64) != 0 ? null : num2;
        num3 = (i & 128) != 0 ? null : num3;
        num4 = (i & 256) != 0 ? null : num4;
        str5 = (i & 512) != 0 ? null : str5;
        num5 = (i & 1024) != 0 ? null : num5;
        str.getClass();
        str2.getClass();
        this.a = wh9Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = num;
        this.g = num2;
        this.h = num3;
        this.i = num4;
        this.j = str5;
        this.k = num5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gpc)) {
            return false;
        }
        gpc gpcVar = (gpc) obj;
        return this.a == gpcVar.a && e77.i(this.b, gpcVar.b) && e77.i(this.c, gpcVar.c) && e77.i(this.d, gpcVar.d) && e77.i(this.e, gpcVar.e) && e77.i(this.f, gpcVar.f) && e77.i(this.g, gpcVar.g) && e77.i(this.h, gpcVar.h) && e77.i(this.i, gpcVar.i) && e77.i(this.j, gpcVar.j) && e77.i(this.k, gpcVar.k);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.h;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.i;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num5 = this.k;
        return iHashCode7 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuickRatePrompt(mediaType=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", backendId=");
        tb2.A(sb, this.c, ", posterUrl=", this.d, ", showBackendId=");
        b3.v(this.f, this.e, ", seasonNumber=", ", episodeNumber=", sb);
        fk2.y(sb, this.g, ", year=", this.h, ", tmdbId=");
        fk2.v(this.i, ", imdbId=", this.j, ", tvdbId=", sb);
        return fk2.n(sb, this.k, ")");
    }
}
