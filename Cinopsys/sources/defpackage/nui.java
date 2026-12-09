package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nui {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;

    public /* synthetic */ nui(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, int i) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (String) null, (i & 256) != 0 ? false : z);
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f;
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nui)) {
            return false;
        }
        nui nuiVar = (nui) obj;
        return e77.i(this.a, nuiVar.a) && e77.i(this.b, nuiVar.b) && e77.i(this.c, nuiVar.c) && e77.i(this.d, nuiVar.d) && e77.i(this.e, nuiVar.e) && e77.i(this.f, nuiVar.f) && e77.i(this.g, nuiVar.g) && e77.i(this.h, nuiVar.h) && this.i == nuiVar.i;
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
        return Boolean.hashCode(this.i) + ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("UserIdentity(slug=", this.a, ", displayName=", this.b, ", avatarUrl=");
        tb2.A(sbT, this.c, ", username=", this.d, ", handle=");
        tb2.A(sbT, this.e, ", joinedAt=", this.f, ", location=");
        tb2.A(sbT, this.g, ", coverUrl=", this.h, ", isVip=");
        return lra.r(sbT, this.i, ")");
    }

    public nui(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = z;
    }
}
