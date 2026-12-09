package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zv4 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final Double e;
    public final String f;
    public final String g;
    public final Double h;

    public zv4(String str, int i, int i2, int i3, Double d, String str2, String str3, Double d2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = d;
        this.f = str2;
        this.g = str3;
        this.h = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zv4)) {
            return false;
        }
        zv4 zv4Var = (zv4) obj;
        return e77.i(this.a, zv4Var.a) && this.b == zv4Var.b && this.c == zv4Var.c && this.d == zv4Var.d && e77.i(this.e, zv4Var.e) && e77.i(this.f, zv4Var.f) && e77.i(this.g, zv4Var.g) && e77.i(this.h, zv4Var.h);
    }

    public final int hashCode() {
        int iB = bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31);
        Double d = this.e;
        int iHashCode = (iB + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d2 = this.h;
        return iHashCode3 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("EpisodeRatingFull(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        lra.B(sbN, this.c, ", userRating=", this.d, ", userRatingPrecise=");
        sbN.append(this.e);
        sbN.append(", ratedAt=");
        sbN.append(this.f);
        sbN.append(", title=");
        sbN.append(this.g);
        sbN.append(", communityRating=");
        sbN.append(this.h);
        sbN.append(")");
        return sbN.toString();
    }
}
