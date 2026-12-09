package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fed {
    public final String a;
    public final String b;
    public final boolean c;
    public final String d;
    public final String e;
    public final Integer f;
    public final Integer g;
    public final int h;
    public final int i;
    public final String j;

    public fed(String str, String str2, boolean z, String str3, String str4, Integer num, Integer num2, int i, int i2, String str5) {
        str.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = str4;
        this.f = num;
        this.g = num2;
        this.h = i;
        this.i = i2;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fed)) {
            return false;
        }
        fed fedVar = (fed) obj;
        return e77.i(this.a, fedVar.a) && e77.i(this.b, fedVar.b) && this.c == fedVar.c && e77.i(this.d, fedVar.d) && e77.i(this.e, fedVar.e) && e77.i(this.f, fedVar.f) && e77.i(this.g, fedVar.g) && this.h == fedVar.h && this.i == fedVar.i && e77.i(this.j, fedVar.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iD = tb2.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        return this.j.hashCode() + bjb.b(this.i, bjb.b(this.h, (iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("RewatchedPlays(backendId=", this.a, ", title=", this.b, ", isMovie=");
        bjb.A(", episodeTitle=", this.d, ", posterUrl=", sbT, this.c);
        b3.v(this.f, this.e, ", seasonNumber=", ", episodeNumber=", sbT);
        sbT.append(this.g);
        sbT.append(", plays=");
        sbT.append(this.h);
        sbT.append(", rewatches=");
        return b3.k(this.i, ", playDates=", this.j, ")", sbT);
    }
}
