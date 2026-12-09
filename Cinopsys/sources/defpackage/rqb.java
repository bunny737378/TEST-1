package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rqb {
    public final wh9 a;
    public final Integer b;
    public final String c;
    public final String d;

    public rqb(wh9 wh9Var, Integer num, String str, String str2) {
        this.a = wh9Var;
        this.b = num;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rqb)) {
            return false;
        }
        rqb rqbVar = (rqb) obj;
        return this.a == rqbVar.a && e77.i(this.b, rqbVar.b) && e77.i(this.c, rqbVar.c) && e77.i(this.d, rqbVar.d);
    }

    public final int hashCode() {
        wh9 wh9Var = this.a;
        int iHashCode = (wh9Var == null ? 0 : wh9Var.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreviewPosterRef(mediaType=");
        sb.append(this.a);
        sb.append(", tmdbId=");
        sb.append(this.b);
        sb.append(", posterUrl=");
        return cg5.r(sb, this.c, ", backendId=", this.d, ")");
    }
}
