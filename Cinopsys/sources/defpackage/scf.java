package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class scf {
    public static final rcf Companion = new rcf();
    public final String a;
    public final Integer b;
    public final obf c;
    public final String d;
    public final zkf e;
    public final String f;
    public final Integer g;

    public /* synthetic */ scf(int i, String str, Integer num, obf obfVar, String str2, zkf zkfVar, String str3, Integer num2) {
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
            this.e = zkfVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num2;
        }
    }

    public final obf a() {
        return this.c;
    }

    public final String b() {
        return this.f;
    }

    public final zkf c() {
        return this.e;
    }

    public final String d() {
        return this.d;
    }

    public final Integer e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof scf)) {
            return false;
        }
        scf scfVar = (scf) obj;
        return e77.i(this.a, scfVar.a) && e77.i(this.b, scfVar.b) && e77.i(this.c, scfVar.c) && e77.i(this.d, scfVar.d) && e77.i(this.e, scfVar.e) && e77.i(this.f, scfVar.f) && e77.i(this.g, scfVar.g);
    }

    public final String f() {
        return this.a;
    }

    public final Integer g() {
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
        zkf zkfVar = this.e;
        int iHashCode5 = (iHashCode4 + (zkfVar == null ? 0 : zkfVar.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.g;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("SimklListMovieMetadata(title=", this.a, ", year=", this.b, ", ids=");
        sbO.append(this.c);
        sbO.append(", released=");
        sbO.append(this.d);
        sbO.append(", ratings=");
        sbO.append(this.e);
        sbO.append(", poster=");
        sbO.append(this.f);
        sbO.append(", runtime=");
        return fk2.n(sbO, this.g, ")");
    }
}
