package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class snh {
    public static final rnh Companion = new rnh();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final Integer g;
    public final String h;
    public final String i;
    public final String j;

    public /* synthetic */ snh(int i, String str, String str2, String str3, String str4, String str5, boolean z, Integer num, String str6, String str7, String str8) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, qnh.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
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
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str8;
        }
    }

    public final boolean a() {
        String str = this.d;
        return str != null && str.equalsIgnoreCase("YouTube");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof snh)) {
            return false;
        }
        snh snhVar = (snh) obj;
        return e77.i(this.a, snhVar.a) && e77.i(this.b, snhVar.b) && e77.i(this.c, snhVar.c) && e77.i(this.d, snhVar.d) && e77.i(this.e, snhVar.e) && this.f == snhVar.f && e77.i(this.g, snhVar.g) && e77.i(this.h, snhVar.h) && e77.i(this.i, snhVar.i) && e77.i(this.j, snhVar.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iE = bjb.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iD = tb2.d((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f);
        Integer num = this.g;
        int iHashCode3 = (iD + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TmdbVideo(id=", this.a, ", name=", this.b, ", key=");
        tb2.A(sbT, this.c, ", site=", this.d, ", type=");
        bvc.x(this.e, ", official=", ", size=", sbT, this.f);
        fk2.v(this.g, ", language=", this.h, ", country=", sbT);
        return cg5.r(sbT, this.i, ", publishedAt=", this.j, ")");
    }
}
