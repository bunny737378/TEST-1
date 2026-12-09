package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ejh {
    public static final djh Companion = new djh();
    public final Double a;
    public final Integer b;
    public final Integer c;
    public final String d;
    public final String e;
    public final Double f;
    public final Integer g;

    public /* synthetic */ ejh(int i, Double d, Integer num, Integer num2, String str, String str2, Double d2, Integer num3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = d2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num3;
        }
    }

    public final String a(String str) {
        String str2 = this.e;
        if (str2 != null) {
            return lra.p("https://image.tmdb.org/t/p/", str, str2);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ejh)) {
            return false;
        }
        ejh ejhVar = (ejh) obj;
        return e77.i(this.a, ejhVar.a) && e77.i(this.b, ejhVar.b) && e77.i(this.c, ejhVar.c) && e77.i(this.d, ejhVar.d) && e77.i(this.e, ejhVar.e) && e77.i(this.f, ejhVar.f) && e77.i(this.g, ejhVar.g);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d2 = this.f;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num3 = this.g;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbImage(aspectRatio=");
        sb.append(this.a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", width=");
        fk2.v(this.c, ", language=", this.d, ", filePath=", sb);
        fk2.z(sb, this.e, ", voteAverage=", this.f, ", voteCount=");
        return fk2.n(sb, this.g, ")");
    }
}
