package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h0e {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final Integer e;
    public final Double f;
    public final boolean g;
    public final Integer h;
    public final int i;

    public /* synthetic */ h0e(int i, int i2, int i3, Integer num, Double d, boolean z, Integer num2, int i4, int i5) {
        this(i, i2, i3, false, (i5 & 16) != 0 ? null : num, (i5 & 32) != 0 ? null : d, (i5 & 64) != 0 ? false : z, (i5 & 128) != 0 ? null : num2, (i5 & 256) != 0 ? i2 : i4);
    }

    public final boolean a() {
        int i = this.c;
        return i > 0 && this.b >= i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0e)) {
            return false;
        }
        h0e h0eVar = (h0e) obj;
        return this.a == h0eVar.a && this.b == h0eVar.b && this.c == h0eVar.c && this.d == h0eVar.d && e77.i(this.e, h0eVar.e) && e77.i(this.f, h0eVar.f) && this.g == h0eVar.g && e77.i(this.h, h0eVar.h) && this.i == h0eVar.i;
    }

    public final int hashCode() {
        int iD = tb2.d(bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d);
        Integer num = this.e;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.f;
        int iD2 = tb2.d((iHashCode + (d == null ? 0 : d.hashCode())) * 31, 31, this.g);
        Integer num2 = this.h;
        return Integer.hashCode(this.i) + ((iD2 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "SeasonWatchState(seasonNumber=", ", watchedEpisodes=", ", totalEpisodes=");
        bvc.y(sbS, this.c, ", isHidden=", this.d, ", userRating=");
        fk2.x(sbS, this.e, ", userRatingPrecise=", this.f, ", isInCustomList=");
        sbS.append(this.g);
        sbS.append(", airedEpisodes=");
        sbS.append(this.h);
        sbS.append(", allWatchedEpisodes=");
        return bjb.r(sbS, this.i, ")");
    }

    public h0e(int i, int i2, int i3, boolean z, Integer num, Double d, boolean z2, Integer num2, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = num;
        this.f = d;
        this.g = z2;
        this.h = num2;
        this.i = i4;
    }
}
