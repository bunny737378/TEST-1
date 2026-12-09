package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class teb {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final Map l;
    public final rzf m;

    public teb(String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Map map, rzf rzfVar) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = map;
        this.m = rzfVar;
    }

    public static teb a(teb tebVar, String str, String str2, String str3) {
        String str4 = tebVar.a;
        List list = tebVar.d;
        String str5 = tebVar.e;
        String str6 = tebVar.f;
        String str7 = tebVar.h;
        String str8 = tebVar.i;
        String str9 = tebVar.j;
        String str10 = tebVar.k;
        Map map = tebVar.l;
        rzf rzfVar = tebVar.m;
        tebVar.getClass();
        str4.getClass();
        str.getClass();
        list.getClass();
        map.getClass();
        rzfVar.getClass();
        return new teb(str4, str, str2, list, str5, str6, str3, str7, str8, str9, str10, map, rzfVar);
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.g;
    }

    public final Map d() {
        return this.l;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof teb)) {
            return false;
        }
        teb tebVar = (teb) obj;
        return e77.i(this.a, tebVar.a) && e77.i(this.b, tebVar.b) && e77.i(this.c, tebVar.c) && e77.i(this.d, tebVar.d) && e77.i(this.e, tebVar.e) && e77.i(this.f, tebVar.f) && e77.i(this.g, tebVar.g) && e77.i(this.h, tebVar.h) && e77.i(this.i, tebVar.i) && e77.i(this.j, tebVar.j) && e77.i(this.k, tebVar.k) && e77.i(this.l, tebVar.l) && e77.i(this.m, tebVar.m);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iF = bjb.f((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iHashCode = (iF + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.k;
        return this.m.hashCode() + bvc.f((iHashCode6 + (str8 != null ? str8.hashCode() : 0)) * 31, 31, this.l);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("PersonDetail(id=", this.a, ", name=", this.b, ", biography=");
        b3.x(sbT, this.c, ", biographySpans=", this.d, ", birthday=");
        tb2.A(sbT, this.e, ", death=", this.f, ", birthplace=");
        tb2.A(sbT, this.g, ", homepage=", this.h, ", gender=");
        tb2.A(sbT, this.i, ", knownForDepartment=", this.j, ", avatarUrl=");
        sbT.append(this.k);
        sbT.append(", externalIds=");
        sbT.append(this.l);
        sbT.append(", socialIds=");
        sbT.append(this.m);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ teb(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, zi8 zi8Var, rzf rzfVar) {
        this(str, str2, str3, mp4.q, str4, str5, str6, str7, str8, str9, str10, zi8Var, rzfVar);
    }
}
