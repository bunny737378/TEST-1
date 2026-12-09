package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i38 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final boolean k;
    public final String l;
    public final List m;
    public final Float n;
    public final boolean o;
    public final n58 p;

    public /* synthetic */ i38(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, boolean z, String str10, List list, boolean z2, int i2) {
        this(str, str2, str3, str4, str5, i, str6, (i2 & 128) != 0 ? null : str7, str8, str9, (i2 & 1024) != 0 ? false : z, (i2 & 2048) != 0 ? null : str10, list, null, (i2 & 16384) != 0 ? false : z2, null);
    }

    public static i38 a(i38 i38Var, List list, Float f, n58 n58Var, int i) {
        String str = i38Var.a;
        String str2 = i38Var.b;
        String str3 = i38Var.c;
        String str4 = i38Var.d;
        String str5 = i38Var.e;
        int i2 = i38Var.f;
        String str6 = i38Var.g;
        String str7 = i38Var.h;
        String str8 = i38Var.i;
        String str9 = i38Var.j;
        boolean z = i38Var.k;
        String str10 = i38Var.l;
        List list2 = (i & 4096) != 0 ? i38Var.m : list;
        Float f2 = (i & 8192) != 0 ? i38Var.n : f;
        boolean z2 = i38Var.o;
        n58 n58Var2 = (i & 32768) != 0 ? i38Var.p : n58Var;
        str.getClass();
        str4.getClass();
        list2.getClass();
        return new i38(str, str2, str3, str4, str5, i2, str6, str7, str8, str9, z, str10, list2, f2, z2, n58Var2);
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i38)) {
            return false;
        }
        i38 i38Var = (i38) obj;
        return e77.i(this.a, i38Var.a) && e77.i(this.b, i38Var.b) && e77.i(this.c, i38Var.c) && e77.i(this.d, i38Var.d) && e77.i(this.e, i38Var.e) && this.f == i38Var.f && e77.i(this.g, i38Var.g) && e77.i(this.h, i38Var.h) && e77.i(this.i, i38Var.i) && e77.i(this.j, i38Var.j) && this.k == i38Var.k && e77.i(this.l, i38Var.l) && e77.i(this.m, i38Var.m) && e77.i(this.n, i38Var.n) && this.o == i38Var.o && e77.i(this.p, i38Var.p);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iE = bjb.e((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.d);
        String str3 = this.e;
        int iB = bjb.b(this.f, (iE + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.g;
        int iHashCode3 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iD = tb2.d((iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.k);
        String str8 = this.l;
        int iF = bjb.f((iD + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.m);
        Float f = this.n;
        int iD2 = tb2.d((iF + (f == null ? 0 : f.hashCode())) * 31, 31, this.o);
        n58 n58Var = this.p;
        return iD2 + (n58Var != null ? n58Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ListDisplayItem(localId=", this.a, ", backendId=", this.b, ", slug=");
        tb2.A(sbT, this.c, ", name=", this.d, ", description=");
        cg5.w(this.f, this.e, ", itemCount=", ", privacy=", sbT);
        tb2.A(sbT, this.g, ", shareLink=", this.h, ", createdAt=");
        tb2.A(sbT, this.i, ", updatedAt=", this.j, ", isDynamic=");
        bjb.A(", listType=", this.l, ", previewPosters=", sbT, this.k);
        sbT.append(this.m);
        sbT.append(", watchProgress=");
        sbT.append(this.n);
        sbT.append(", showProgress=");
        sbT.append(this.o);
        sbT.append(", listProgress=");
        sbT.append(this.p);
        sbT.append(")");
        return sbT.toString();
    }

    public i38(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, boolean z, String str10, List list, Float f, boolean z2, n58 n58Var) {
        str.getClass();
        str4.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = z;
        this.l = str10;
        this.m = list;
        this.n = f;
        this.o = z2;
        this.p = n58Var;
    }
}
