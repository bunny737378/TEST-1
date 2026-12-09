package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sqf {
    public static final rqf Companion = new rqf();
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final wa7 h;
    public final xaf i;

    public /* synthetic */ sqf(int i, String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, wa7 wa7Var, xaf xafVar) {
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
            this.g = num2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = wa7Var;
        }
        if ((i & 256) == 0) {
            this.i = new xaf();
        } else {
            this.i = xafVar;
        }
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.b;
    }

    public final xaf c() {
        return this.i;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sqf)) {
            return false;
        }
        sqf sqfVar = (sqf) obj;
        return e77.i(this.a, sqfVar.a) && e77.i(this.b, sqfVar.b) && e77.i(this.c, sqfVar.c) && e77.i(this.d, sqfVar.d) && e77.i(this.e, sqfVar.e) && e77.i(this.f, sqfVar.f) && e77.i(this.g, sqfVar.g) && e77.i(this.h, sqfVar.h) && e77.i(this.i, sqfVar.i);
    }

    public final String f() {
        return this.f;
    }

    public final Integer g() {
        return this.c;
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
        Integer num2 = this.g;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        wa7 wa7Var = this.h;
        return this.i.hashCode() + ((iHashCode7 + (wa7Var != null ? wa7Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklUserRecommendationDto(title=", this.a, ", enTitle=", this.b, ", year=");
        fk2.v(this.c, ", poster=", this.d, ", animeType=", sbT);
        tb2.A(sbT, this.e, ", type=", this.f, ", usersCount=");
        sbT.append(this.g);
        sbT.append(", usersPercent=");
        sbT.append(this.h);
        sbT.append(", ids=");
        sbT.append(this.i);
        sbT.append(")");
        return sbT.toString();
    }
}
