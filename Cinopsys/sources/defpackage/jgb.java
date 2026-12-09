package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jgb {
    public final long a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    public /* synthetic */ jgb(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        this(0L, (i & 2) != 0 ? null : str, num, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, str4, str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jgb)) {
            return false;
        }
        jgb jgbVar = (jgb) obj;
        return this.a == jgbVar.a && e77.i(this.b, jgbVar.b) && e77.i(this.c, jgbVar.c) && e77.i(this.d, jgbVar.d) && e77.i(this.e, jgbVar.e) && e77.i(this.f, jgbVar.f) && e77.i(this.g, jgbVar.g) && e77.i(this.h, jgbVar.h) && e77.i(this.i, jgbVar.i);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iE = bjb.e((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f);
        String str4 = this.g;
        int iHashCode5 = (iE + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "PersonEntity(id=", ", backendId=", this.b);
        sbJ.append(", tmdbId=");
        sbJ.append(this.c);
        sbJ.append(", imdbId=");
        sbJ.append(this.d);
        tb2.A(sbJ, ", slug=", this.e, ", name=", this.f);
        tb2.A(sbJ, ", headshotUrl=", this.g, ", knownFor=", this.h);
        return bjb.t(sbJ, ", birthday=", this.i, ")");
    }

    public jgb(long j, String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7) {
        str4.getClass();
        this.a = j;
        this.b = str;
        this.c = num;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
    }
}
