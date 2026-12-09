package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gt7 {
    public static final ft7 Companion = new ft7();
    public static final zj7[] m = {null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new rm5(26))};
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;
    public final String j;
    public final String k;
    public final List l;

    public /* synthetic */ gt7(int i, String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, int i2, String str8, String str9, List list) {
        if (788 != (i & 788)) {
            n7b.c0(i, 788, et7.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        this.c = str2;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        this.e = str4;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
        this.i = i2;
        this.j = str8;
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str9;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gt7)) {
            return false;
        }
        gt7 gt7Var = (gt7) obj;
        return e77.i(this.a, gt7Var.a) && e77.i(this.b, gt7Var.b) && e77.i(this.c, gt7Var.c) && e77.i(this.d, gt7Var.d) && e77.i(this.e, gt7Var.e) && e77.i(this.f, gt7Var.f) && e77.i(this.g, gt7Var.g) && e77.i(this.h, gt7Var.h) && this.i == gt7Var.i && e77.i(this.j, gt7Var.j) && e77.i(this.k, gt7Var.k) && e77.i(this.l, gt7Var.l);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        int iE2 = bjb.e((iE + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        int iHashCode2 = (iE2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iE3 = bjb.e(bjb.b(this.i, (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31), 31, this.j);
        String str6 = this.k;
        int iHashCode4 = (iE3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List list = this.l;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("LikedListBackup(listBackendId=", this.a, ", listTraktId=", this.b, ", ownerSlug=");
        tb2.A(sbO, this.c, ", ownerUsername=", this.d, ", listName=");
        tb2.A(sbO, this.e, ", listSlug=", this.f, ", description=");
        tb2.A(sbO, this.g, ", privacy=", this.h, ", itemCount=");
        fk2.u(this.i, ", likedAt=", this.j, ", listUpdatedAt=", sbO);
        sbO.append(this.k);
        sbO.append(", posterUrls=");
        sbO.append(this.l);
        sbO.append(")");
        return sbO.toString();
    }

    public gt7(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, List list) {
        bjb.z(str2, str4, str8);
        this.a = str;
        this.b = null;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = i;
        this.j = str8;
        this.k = str9;
        this.l = list;
    }
}
