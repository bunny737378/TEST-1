package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yqc {
    public final String a;
    public final int b;
    public final double c;
    public final int d;

    public yqc(String str, int i, double d, int i2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = d;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yqc)) {
            return false;
        }
        yqc yqcVar = (yqc) obj;
        return e77.i(this.a, yqcVar.a) && this.b == yqcVar.b && Double.compare(this.c, yqcVar.c) == 0 && this.d == yqcVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((Double.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("RatedGenreAverage(genreName=", this.b, this.a, ", genreId=", ", avgRating=");
        sbN.append(this.c);
        sbN.append(", ratingCount=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
