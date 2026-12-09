package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qlf {
    public static final plf Companion = new plf();
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final Boolean g;
    public final xaf h;

    public /* synthetic */ qlf(int i, String str, String str2, Integer num, String str3, String str4, String str5, Boolean bool, xaf xafVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = bool;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = xafVar;
        }
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.b;
    }

    public final xaf c() {
        return this.h;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qlf)) {
            return false;
        }
        qlf qlfVar = (qlf) obj;
        return e77.i(this.a, qlfVar.a) && e77.i(this.b, qlfVar.b) && e77.i(this.c, qlfVar.c) && e77.i(this.d, qlfVar.d) && e77.i(this.e, qlfVar.e) && e77.i(this.f, qlfVar.f) && e77.i(this.g, qlfVar.g) && e77.i(this.h, qlfVar.h);
    }

    public final String f() {
        return this.a;
    }

    public final Integer g() {
        return this.c;
    }

    public final Boolean h() {
        return this.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.g;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        xaf xafVar = this.h;
        return iHashCode7 + (xafVar != null ? xafVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklRelationDto(title=", this.a, ", enTitle=", this.b, ", year=");
        fk2.v(this.c, ", poster=", this.d, ", animeType=", sbT);
        tb2.A(sbT, this.e, ", relationType=", this.f, ", isDirect=");
        sbT.append(this.g);
        sbT.append(", ids=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
