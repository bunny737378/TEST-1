package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rzf {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public /* synthetic */ rzf(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, null, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, null);
    }

    public static String a(String str) {
        String string;
        if (str == null || (string = xcg.y1(str).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rzf)) {
            return false;
        }
        rzf rzfVar = (rzf) obj;
        return e77.i(this.a, rzfVar.a) && e77.i(this.b, rzfVar.b) && e77.i(this.c, rzfVar.c) && e77.i(this.d, rzfVar.d) && e77.i(this.e, rzfVar.e) && e77.i(this.f, rzfVar.f) && e77.i(this.g, rzfVar.g) && e77.i(this.h, rzfVar.h);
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
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.h;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SocialIds(twitter=", this.a, ", instagram=", this.b, ", facebook=");
        tb2.A(sbT, this.c, ", wikipedia=", this.d, ", tiktok=");
        tb2.A(sbT, this.e, ", youtube=", this.f, ", wikidata=");
        return cg5.r(sbT, this.g, ", wikipediaLanguage=", this.h, ")");
    }

    public rzf(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }
}
