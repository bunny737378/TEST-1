package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fdf {
    public static final edf Companion = new edf();
    public final String a;
    public final Integer b;
    public final obf c;
    public final String d;
    public final String e;
    public final Integer f;
    public final zkf g;
    public final String h;

    public /* synthetic */ fdf(int i, String str, Integer num, obf obfVar, String str2, String str3, Integer num2, zkf zkfVar, String str4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = obfVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = zkfVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
    }

    public final String a() {
        return this.e;
    }

    public final obf b() {
        return this.c;
    }

    public final String c() {
        return this.h;
    }

    public final zkf d() {
        return this.g;
    }

    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fdf)) {
            return false;
        }
        fdf fdfVar = (fdf) obj;
        return e77.i(this.a, fdfVar.a) && e77.i(this.b, fdfVar.b) && e77.i(this.c, fdfVar.c) && e77.i(this.d, fdfVar.d) && e77.i(this.e, fdfVar.e) && e77.i(this.f, fdfVar.f) && e77.i(this.g, fdfVar.g) && e77.i(this.h, fdfVar.h);
    }

    public final String f() {
        return this.a;
    }

    public final Integer g() {
        return this.f;
    }

    public final Integer h() {
        return this.b;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        obf obfVar = this.c;
        int iHashCode3 = (iHashCode2 + (obfVar == null ? 0 : obfVar.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        zkf zkfVar = this.g;
        int iHashCode7 = (iHashCode6 + (zkfVar == null ? 0 : zkfVar.hashCode())) * 31;
        String str4 = this.h;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("SimklListShowMetadata(title=", this.a, ", year=", this.b, ", ids=");
        sbO.append(this.c);
        sbO.append(", status=");
        sbO.append(this.d);
        sbO.append(", firstAired=");
        b3.v(this.f, this.e, ", totalEpisodes=", ", ratings=", sbO);
        sbO.append(this.g);
        sbO.append(", poster=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
