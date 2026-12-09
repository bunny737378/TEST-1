package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class dt7 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final ArrayList i;

    public dt7(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, ArrayList arrayList) {
        bjb.z(str, str2, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = i;
        this.i = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dt7)) {
            return false;
        }
        dt7 dt7Var = (dt7) obj;
        return e77.i(this.a, dt7Var.a) && e77.i(this.b, dt7Var.b) && e77.i(this.c, dt7Var.c) && e77.i(this.d, dt7Var.d) && e77.i(this.e, dt7Var.e) && e77.i(this.f, dt7Var.f) && e77.i(this.g, dt7Var.g) && this.h == dt7Var.h && this.i.equals(dt7Var.i);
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
        return this.i.hashCode() + bjb.b(this.h, (iHashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("LikeListMetadata(backendId=", this.a, ", ownerSlug=", this.b, ", ownerUsername=");
        tb2.A(sbT, this.c, ", listName=", this.d, ", listSlug=");
        tb2.A(sbT, this.e, ", description=", this.f, ", privacy=");
        cg5.w(this.h, this.g, ", itemCount=", ", previewPosterUrls=", sbT);
        sbT.append(this.i);
        sbT.append(")");
        return sbT.toString();
    }
}
