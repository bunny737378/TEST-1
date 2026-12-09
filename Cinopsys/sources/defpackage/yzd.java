package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yzd {
    public final int a;
    public final int b;
    public final int c;
    public final Integer d;
    public final Double e;

    public yzd(int i, int i2, int i3, Integer num, Double d) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = num;
        this.e = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yzd)) {
            return false;
        }
        yzd yzdVar = (yzd) obj;
        return this.a == yzdVar.a && this.b == yzdVar.b && this.c == yzdVar.c && e77.i(this.d, yzdVar.d) && e77.i(this.e, yzdVar.e);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        Integer num = this.d;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.e;
        return iHashCode + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "SeasonProgress(seasonNumber=", ", airedEpisodes=", ", completedEpisodes=");
        sbS.append(this.c);
        sbS.append(", userRating=");
        sbS.append(this.d);
        sbS.append(", userRatingPrecise=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
