package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sui {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;
    public final utb m;
    public final List n;
    public final List o;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ sui(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, String str6, String str7, String str8, boolean z3, int i) {
        String str9 = (i & 4) != 0 ? null : str3;
        boolean z4 = (i & 16) != 0 ? false : z;
        boolean z5 = (i & 32) != 0 ? false : z2;
        String str10 = (i & 64) != 0 ? null : str5;
        String str11 = (i & 128) != 0 ? null : str6;
        String str12 = (i & 256) != 0 ? null : str7;
        String str13 = (i & 512) != 0 ? null : str8;
        boolean z6 = (i & 2048) != 0 ? false : z3;
        mp4 mp4Var = mp4.q;
        this(str, str2, str9, str4, z4, z5, str10, str11, str12, str13, null, z6, null, mp4Var, mp4Var);
    }

    public static sui a(sui suiVar, boolean z, String str, String str2, String str3, utb utbVar, ArrayList arrayList, List list) {
        String str4 = suiVar.a;
        String str5 = suiVar.b;
        String str6 = suiVar.c;
        String str7 = suiVar.d;
        boolean z2 = suiVar.f;
        String str8 = suiVar.h;
        String str9 = suiVar.j;
        boolean z3 = suiVar.l;
        str4.getClass();
        str5.getClass();
        str7.getClass();
        return new sui(str4, str5, str6, str7, z, z2, str, str8, str2, str9, str3, z3, utbVar, arrayList, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sui)) {
            return false;
        }
        sui suiVar = (sui) obj;
        return e77.i(this.a, suiVar.a) && e77.i(this.b, suiVar.b) && e77.i(this.c, suiVar.c) && e77.i(this.d, suiVar.d) && this.e == suiVar.e && this.f == suiVar.f && e77.i(this.g, suiVar.g) && e77.i(this.h, suiVar.h) && e77.i(this.i, suiVar.i) && e77.i(this.j, suiVar.j) && e77.i(this.k, suiVar.k) && this.l == suiVar.l && e77.i(this.m, suiVar.m) && e77.i(this.n, suiVar.n) && e77.i(this.o, suiVar.o);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iD = tb2.d(tb2.d(bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str2 = this.g;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.k;
        int iD2 = tb2.d((iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.l);
        utb utbVar = this.m;
        return this.o.hashCode() + bjb.f((iD2 + (utbVar != null ? utbVar.hashCode() : 0)) * 31, 31, this.n);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("UserProfileInfo(username=", this.a, ", displayName=", this.b, ", avatarUrl=");
        tb2.A(sbT, this.c, ", slug=", this.d, ", isPrivate=");
        ee6.t(sbT, this.e, ", vip=", this.f, ", joinedAt=");
        tb2.A(sbT, this.g, ", lastActiveAt=", this.h, ", about=");
        tb2.A(sbT, this.i, ", location=", this.j, ", countryCode=");
        bvc.x(this.k, ", followsYou=", ", activityLevel=", sbT, this.l);
        sbT.append(this.m);
        sbT.append(", streamingServices=");
        sbT.append(this.n);
        sbT.append(", socialLinks=");
        return ee6.i(")", sbT, this.o);
    }

    public sui(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, String str6, String str7, String str8, String str9, boolean z3, utb utbVar, List list, List list2) {
        bjb.z(str, str2, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = z2;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = z3;
        this.m = utbVar;
        this.n = list;
        this.o = list2;
    }
}
