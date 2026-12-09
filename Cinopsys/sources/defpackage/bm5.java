package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bm5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final String h;
    public final String i;
    public final List j;
    public final int k;
    public final String l;
    public final String m;

    public bm5(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, List list, int i2, String str9, String str10) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        str7.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = i;
        this.h = str7;
        this.i = str8;
        this.j = list;
        this.k = i2;
        this.l = str9;
        this.m = str10;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.h;
    }

    public final int c() {
        return this.g;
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
        if (!(obj instanceof bm5)) {
            return false;
        }
        bm5 bm5Var = (bm5) obj;
        return e77.i(this.a, bm5Var.a) && e77.i(this.b, bm5Var.b) && e77.i(this.c, bm5Var.c) && e77.i(this.d, bm5Var.d) && e77.i(this.e, bm5Var.e) && e77.i(this.f, bm5Var.f) && this.g == bm5Var.g && e77.i(this.h, bm5Var.h) && e77.i(this.i, bm5Var.i) && e77.i(this.j, bm5Var.j) && this.k == bm5Var.k && e77.i(this.l, bm5Var.l) && e77.i(this.m, bm5Var.m);
    }

    public final String f() {
        return this.m;
    }

    public final String g() {
        return this.i;
    }

    public final String h() {
        return this.l;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iE2 = bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iHashCode = (iE2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iE3 = bjb.e(bjb.b(this.g, (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.h);
        String str4 = this.i;
        int iHashCode2 = (iE3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list = this.j;
        int iB = bjb.b(this.k, (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31, 31);
        String str5 = this.l;
        int iHashCode3 = (iB + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        return iHashCode3 + (str6 != null ? str6.hashCode() : 0);
    }

    public final int i() {
        return this.k;
    }

    public final String j() {
        return this.b;
    }

    public final String k() {
        return this.c;
    }

    public final List l() {
        return this.j;
    }

    public final String m() {
        return this.f;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("FollowedListEntity(listBackendId=", this.a, ", ownerSlug=", this.b, ", ownerUsername=");
        tb2.A(sbT, this.c, ", listName=", this.d, ", description=");
        tb2.A(sbT, this.e, ", privacy=", this.f, ", itemCount=");
        fk2.u(this.g, ", followedAt=", this.h, ", listUpdatedAt=", sbT);
        b3.x(sbT, this.i, ", posterUrls=", this.j, ", newItems=");
        fk2.u(this.k, ", lockedReason=", this.l, ", listType=", sbT);
        return tb2.q(sbT, this.m, ")");
    }
}
