package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oba {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final Integer e;
    public final String f;

    public oba(int i, int i2, Integer num, String str, String str2, String str3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = num;
        this.f = str3;
    }

    public static oba a(oba obaVar, String str) {
        int i = obaVar.a;
        int i2 = obaVar.b;
        String str2 = obaVar.d;
        Integer num = obaVar.e;
        String str3 = obaVar.f;
        obaVar.getClass();
        return new oba(i, i2, num, str, str2, str3);
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oba)) {
            return false;
        }
        oba obaVar = (oba) obj;
        return this.a == obaVar.a && this.b == obaVar.b && e77.i(this.c, obaVar.c) && e77.i(this.d, obaVar.d) && e77.i(this.e, obaVar.e) && e77.i(this.f, obaVar.f);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "NextEpisodeInfo(seasonNumber=", ", episodeNumber=", ", title=");
        tb2.A(sbS, this.c, ", firstAired=", this.d, ", userRating=");
        sbS.append(this.e);
        sbS.append(", episodeType=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
