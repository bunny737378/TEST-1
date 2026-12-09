package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fgh {
    public static final egh Companion = new egh();
    public final Integer a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Double i;

    public /* synthetic */ fgh(int i, Integer num, String str, String str2, Integer num2, Integer num3, String str3, Integer num4, String str4, Double d) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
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
            this.d = num2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = d;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fgh)) {
            return false;
        }
        fgh fghVar = (fgh) obj;
        return e77.i(this.a, fghVar.a) && e77.i(this.b, fghVar.b) && e77.i(this.c, fghVar.c) && e77.i(this.d, fghVar.d) && e77.i(this.e, fghVar.e) && e77.i(this.f, fghVar.f) && e77.i(this.g, fghVar.g) && e77.i(this.h, fghVar.h) && e77.i(this.i, fghVar.i);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num4 = this.g;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.i;
        return iHashCode8 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbEpisodeBrief(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", overview=");
        b3.v(this.d, this.c, ", seasonNumber=", ", episodeNumber=", sb);
        fk2.v(this.e, ", airDate=", this.f, ", runtime=", sb);
        fk2.v(this.g, ", stillPath=", this.h, ", voteAverage=", sb);
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
