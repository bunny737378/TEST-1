package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class igh {
    public static final hgh Companion = new hgh();
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Double i;

    public /* synthetic */ igh(int i, int i2, String str, String str2, int i3, int i4, String str3, Integer num, String str4, Double d) {
        if (27 != (i & 27)) {
            n7b.c0(i, 27, ggh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        this.d = i3;
        this.e = i4;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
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

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof igh)) {
            return false;
        }
        igh ighVar = (igh) obj;
        return this.a == ighVar.a && e77.i(this.b, ighVar.b) && e77.i(this.c, ighVar.c) && this.d == ighVar.d && this.e == ighVar.e && e77.i(this.f, ighVar.f) && e77.i(this.g, ighVar.g) && e77.i(this.h, ighVar.h) && e77.i(this.i, ighVar.i);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iB = bjb.b(this.e, bjb.b(this.d, (iE + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.f;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.i;
        return iHashCode3 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbEpisodeDetails(id=", this.a, ", name=", this.b, ", overview=");
        cg5.w(this.d, this.c, ", seasonNumber=", ", episodeNumber=", sbS);
        fk2.u(this.e, ", airDate=", this.f, ", runtime=", sbS);
        fk2.v(this.g, ", stillPath=", this.h, ", voteAverage=", sbS);
        sbS.append(this.i);
        sbS.append(")");
        return sbS.toString();
    }
}
