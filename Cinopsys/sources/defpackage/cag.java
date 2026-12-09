package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cag {
    public final wh9 a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final Integer e;

    public cag(wh9 wh9Var, String str, Integer num, Integer num2, Integer num3) {
        wh9Var.getClass();
        str.getClass();
        this.a = wh9Var;
        this.b = str;
        this.c = num;
        this.d = num2;
        this.e = num3;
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

    public final Integer d() {
        return this.c;
    }

    public final Integer e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cag)) {
            return false;
        }
        cag cagVar = (cag) obj;
        return this.a == cagVar.a && e77.i(this.b, cagVar.b) && e77.i(this.c, cagVar.c) && e77.i(this.d, cagVar.d) && e77.i(this.e, cagVar.e);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 961, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StopCheckInRequest(mediaType=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", progress=0.0, seasonNumber=");
        fk2.y(sb, this.c, ", episodeNumber=", this.d, ", tmdbId=");
        return fk2.n(sb, this.e, ")");
    }

    public /* synthetic */ cag(wh9 wh9Var, String str) {
        this(wh9Var, str, null, null, null);
    }
}
