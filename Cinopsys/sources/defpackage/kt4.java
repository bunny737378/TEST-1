package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kt4 {
    public final int a;
    public final int b;
    public final String c;
    public final Long d;
    public final Integer e;
    public final Object f;

    public kt4(int i, int i2, String str, Long l, Integer num, Object obj) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = l;
        this.e = num;
        this.f = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt4)) {
            return false;
        }
        kt4 kt4Var = (kt4) obj;
        return this.a == kt4Var.a && this.b == kt4Var.b && e77.i(this.c, kt4Var.c) && e77.i(this.d, kt4Var.d) && e77.i(this.e, kt4Var.e) && this.f.equals(kt4Var.f);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.e;
        return this.f.hashCode() + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "EpisodeCandidate(season=", ", number=", ", title=");
        sbS.append(this.c);
        sbS.append(", airedAtMs=");
        sbS.append(this.d);
        sbS.append(", tmdbId=");
        sbS.append(this.e);
        sbS.append(", ref=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
