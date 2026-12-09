package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ypa {
    public final boolean a;
    public final String b;
    public final Integer c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final Integer g;

    public ypa(boolean z, String str, Integer num, String str2, Integer num2, Integer num3, Integer num4) {
        this.a = z;
        this.b = str;
        this.c = num;
        this.d = str2;
        this.e = num2;
        this.f = num3;
        this.g = num4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ypa)) {
            return false;
        }
        ypa ypaVar = (ypa) obj;
        return this.a == ypaVar.a && e77.i(this.b, ypaVar.b) && e77.i(this.c, ypaVar.c) && e77.i(this.d, ypaVar.d) && e77.i(this.e, ypaVar.e) && e77.i(this.f, ypaVar.f) && e77.i(this.g, ypaVar.g);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        return iHashCode6 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenInTarget(isMovie=");
        sb.append(this.a);
        sb.append(", imdbId=");
        sb.append(this.b);
        sb.append(", tmdbId=");
        fk2.v(this.c, ", title=", this.d, ", year=", sb);
        fk2.y(sb, this.e, ", seasonNumber=", this.f, ", episodeNumber=");
        return fk2.n(sb, this.g, ")");
    }

    public /* synthetic */ ypa(boolean z, String str, Integer num, String str2, Integer num2) {
        this(z, str, num, str2, num2, null, null);
    }
}
