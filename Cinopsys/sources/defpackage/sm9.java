package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sm9 {
    public final String a;
    public final int b;
    public final int c;
    public final Integer d;
    public final boolean e;
    public final String f;
    public final Double g;
    public final boolean h;

    public sm9(String str, int i, int i2, Integer num, boolean z, String str2, Double d, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = num;
        this.e = z;
        this.f = str2;
        this.g = d;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sm9)) {
            return false;
        }
        sm9 sm9Var = (sm9) obj;
        return e77.i(this.a, sm9Var.a) && this.b == sm9Var.b && this.c == sm9Var.c && e77.i(this.d, sm9Var.d) && this.e == sm9Var.e && e77.i(this.f, sm9Var.f) && e77.i(this.g, sm9Var.g) && this.h == sm9Var.h;
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        Integer num = this.d;
        int iD = tb2.d((iB + (num == null ? 0 : num.hashCode())) * 31, 31, this.e);
        String str = this.f;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.g;
        return Boolean.hashCode(this.h) + ((iHashCode + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("MirrorEpisodeRow(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        sbN.append(this.c);
        sbN.append(", tmdbId=");
        sbN.append(this.d);
        sbN.append(", watched=");
        bjb.A(", watchedMinute=", this.f, ", rating=", sbN, this.e);
        sbN.append(this.g);
        sbN.append(", ratingConfirmed=");
        sbN.append(this.h);
        sbN.append(")");
        return sbN.toString();
    }
}
