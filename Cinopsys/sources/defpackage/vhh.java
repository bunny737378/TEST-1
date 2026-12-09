package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vhh {
    public static final uhh Companion = new uhh();
    public final int a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final Integer e;

    public /* synthetic */ vhh(int i, int i2, String str, Integer num, Integer num2, Integer num3) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, thh.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vhh)) {
            return false;
        }
        vhh vhhVar = (vhh) obj;
        return this.a == vhhVar.a && e77.i(this.b, vhhVar.b) && e77.i(this.c, vhhVar.c) && e77.i(this.d, vhhVar.d) && e77.i(this.e, vhhVar.e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbFindTvEpisodeResult(id=", this.a, ", name=", this.b, ", episodeNumber=");
        fk2.y(sbS, this.c, ", seasonNumber=", this.d, ", showId=");
        return fk2.n(sbS, this.e, ")");
    }
}
