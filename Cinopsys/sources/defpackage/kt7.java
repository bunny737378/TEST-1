package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kt7 {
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

    public kt7(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, List list, int i2, String str9) {
        str.getClass();
        str2.getClass();
        str5.getClass();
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt7)) {
            return false;
        }
        kt7 kt7Var = (kt7) obj;
        return e77.i(this.a, kt7Var.a) && e77.i(this.b, kt7Var.b) && e77.i(this.c, kt7Var.c) && e77.i(this.d, kt7Var.d) && e77.i(this.e, kt7Var.e) && e77.i(this.f, kt7Var.f) && this.g == kt7Var.g && e77.i(this.h, kt7Var.h) && e77.i(this.i, kt7Var.i) && e77.i(this.j, kt7Var.j) && this.k == kt7Var.k && e77.i(this.l, kt7Var.l);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iE2 = bjb.e((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        int iE3 = bjb.e(bjb.b(this.g, (iE2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.h);
        String str4 = this.i;
        int iB = bjb.b(this.k, bjb.f((iE3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.j), 31);
        String str5 = this.l;
        return iB + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("LikedListDisplayItem(listBackendId=", this.a, ", ownerSlug=", this.b, ", ownerUsername=");
        tb2.A(sbT, this.c, ", listSlug=", this.d, ", name=");
        tb2.A(sbT, this.e, ", description=", this.f, ", itemCount=");
        fk2.u(this.g, ", likedAt=", this.h, ", listUpdatedAt=", sbT);
        b3.x(sbT, this.i, ", previewPosters=", this.j, ", newItems=");
        return b3.k(this.k, ", lockedReason=", this.l, ")", sbT);
    }

    public /* synthetic */ kt7(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, ArrayList arrayList) {
        this(str, str2, str3, str4, str5, str6, i, str7, str8, arrayList, 0, null);
    }
}
