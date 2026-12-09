package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class euf {
    public final int a;
    public final int b;
    public final String c;
    public final boolean d;
    public final int e;
    public final Integer f;
    public final Integer g;

    public euf(int i, int i2, String str, boolean z, int i3, Integer num, Integer num2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = z;
        this.e = i3;
        this.f = num;
        this.g = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof euf)) {
            return false;
        }
        euf eufVar = (euf) obj;
        return this.a == eufVar.a && this.b == eufVar.b && this.c.equals(eufVar.c) && this.d == eufVar.d && this.e == eufVar.e && e77.i(this.f, eufVar.f) && e77.i(this.g, eufVar.g);
    }

    public final int hashCode() {
        int iB = bjb.b(this.e, tb2.d(bjb.e(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31);
        Integer num = this.f;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "SkippedNudge(upToSeason=", ", upToEpisode=", ", watchedAt=");
        bvc.x(this.c, ", useEpisodeAirDates=", ", count=", sbS, this.d);
        sbS.append(this.e);
        sbS.append(", rangeStart=");
        sbS.append(this.f);
        sbS.append(", rangeEnd=");
        return fk2.n(sbS, this.g, ")");
    }
}
