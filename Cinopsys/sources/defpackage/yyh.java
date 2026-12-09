package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yyh {
    public static final xyh Companion = new xyh();
    public final int a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final Integer f;
    public final alb g;

    public /* synthetic */ yyh(int i, int i2, String str, String str2, Integer num, Integer num2, Integer num3, alb albVar) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, wyh.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = albVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yyh)) {
            return false;
        }
        yyh yyhVar = (yyh) obj;
        return this.a == yyhVar.a && e77.i(this.b, yyhVar.b) && e77.i(this.c, yyhVar.c) && e77.i(this.d, yyhVar.d) && e77.i(this.e, yyhVar.e) && e77.i(this.f, yyhVar.f) && e77.i(this.g, yyhVar.g);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        alb albVar = this.g;
        return iHashCode6 + (albVar != null ? albVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TraktIds(trakt=", this.a, ", slug=", this.b, ", imdb=");
        b3.v(this.d, this.c, ", tmdb=", ", tvdb=", sbS);
        fk2.y(sbS, this.e, ", tvrage=", this.f, ", plex=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }

    public yyh(int i, int i2, Integer num, String str, String str2) {
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        num = (i2 & 8) != 0 ? null : num;
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = num;
        this.e = null;
        this.f = null;
        this.g = null;
    }
}
