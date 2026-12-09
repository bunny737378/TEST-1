package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lt7 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final String i;
    public final String j;
    public final List k;

    public lt7(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, List list) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        str8.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = i;
        this.i = str8;
        this.j = str9;
        this.k = list;
    }

    public final String a() {
        return this.f;
    }

    public final int b() {
        return this.h;
    }

    public final String c() {
        return this.i;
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
        if (!(obj instanceof lt7)) {
            return false;
        }
        lt7 lt7Var = (lt7) obj;
        return e77.i(this.a, lt7Var.a) && e77.i(this.b, lt7Var.b) && e77.i(this.c, lt7Var.c) && e77.i(this.d, lt7Var.d) && e77.i(this.e, lt7Var.e) && e77.i(this.f, lt7Var.f) && e77.i(this.g, lt7Var.g) && this.h == lt7Var.h && e77.i(this.i, lt7Var.i) && e77.i(this.j, lt7Var.j) && e77.i(this.k, lt7Var.k);
    }

    public final String f() {
        return this.e;
    }

    public final String g() {
        return this.j;
    }

    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iE2 = bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iHashCode = (iE2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iE3 = bjb.e(bjb.b(this.h, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31, this.i);
        String str5 = this.j;
        int iHashCode3 = (iE3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List list = this.k;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String i() {
        return this.c;
    }

    public final List j() {
        return this.k;
    }

    public final String k() {
        return this.g;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("LikedListEntity(listBackendId=", this.a, ", ownerSlug=", this.b, ", ownerUsername=");
        tb2.A(sbT, this.c, ", listName=", this.d, ", listSlug=");
        tb2.A(sbT, this.e, ", description=", this.f, ", privacy=");
        cg5.w(this.h, this.g, ", itemCount=", ", likedAt=", sbT);
        tb2.A(sbT, this.i, ", listUpdatedAt=", this.j, ", posterUrls=");
        return ee6.i(")", sbT, this.k);
    }

    public /* synthetic */ lt7(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, ArrayList arrayList, int i2) {
        this(str, str2, str3, str4, str5, str6, str7, i, str8, (i2 & 512) != 0 ? null : str9, (i2 & 1024) != 0 ? null : arrayList);
    }
}
