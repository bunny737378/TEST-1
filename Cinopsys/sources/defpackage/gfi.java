package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gfi {
    public static final ffi Companion = new ffi();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;

    public /* synthetic */ gfi(int i, String str, String str2, String str3, String str4, Integer num, boolean z, String str5, String str6, String str7) {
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
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
    }

    public final String a() {
        return this.i;
    }

    public final boolean b() {
        return this.f;
    }

    public final String c() {
        return this.g;
    }

    public final Integer d() {
        return this.e;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gfi)) {
            return false;
        }
        gfi gfiVar = (gfi) obj;
        return e77.i(this.a, gfiVar.a) && e77.i(this.b, gfiVar.b) && e77.i(this.c, gfiVar.c) && e77.i(this.d, gfiVar.d) && e77.i(this.e, gfiVar.e) && this.f == gfiVar.f && e77.i(this.g, gfiVar.g) && e77.i(this.h, gfiVar.h) && e77.i(this.i, gfiVar.i);
    }

    public final String f() {
        return this.d;
    }

    public final String g() {
        return this.b;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.e;
        int iD = tb2.d((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31, 31, this.f);
        String str5 = this.g;
        int iHashCode5 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktVideo(title=", this.a, ", url=", this.b, ", site=");
        tb2.A(sbT, this.c, ", type=", this.d, ", size=");
        sbT.append(this.e);
        sbT.append(", official=");
        sbT.append(this.f);
        sbT.append(", publishedAt=");
        tb2.A(sbT, this.g, ", country=", this.h, ", language=");
        return tb2.q(sbT, this.i, ")");
    }
}
