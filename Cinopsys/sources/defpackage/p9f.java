package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p9f {
    public final String a;
    public final String b;
    public final Integer c;
    public final int d;
    public final int e;

    public p9f(int i, int i2, Integer num, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9f)) {
            return false;
        }
        p9f p9fVar = (p9f) obj;
        return e77.i(this.a, p9fVar.a) && e77.i(this.b, p9fVar.b) && e77.i(this.c, p9fVar.c) && this.d == p9fVar.d && this.e == p9fVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        return Integer.hashCode(this.e) + bjb.b(this.d, (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklEpisodeRef(simklId=", this.a, ", title=", this.b, ", year=");
        sbT.append(this.c);
        sbT.append(", season=");
        sbT.append(this.d);
        sbT.append(", number=");
        return bjb.r(sbT, this.e, ")");
    }
}
