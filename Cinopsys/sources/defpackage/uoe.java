package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class uoe {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final List j;
    public final String k;
    public final String l;

    public uoe(String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z, boolean z2, List list, String str7, String str8, int i2) {
        z = (i2 & 128) != 0 ? false : z;
        z2 = (i2 & 256) != 0 ? false : z2;
        list = (i2 & 512) != 0 ? mp4.q : list;
        str7 = (i2 & 1024) != 0 ? null : str7;
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = i;
        this.h = z;
        this.i = z2;
        this.j = list;
        this.k = str7;
        this.l = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uoe)) {
            return false;
        }
        uoe uoeVar = (uoe) obj;
        return e77.i(this.a, uoeVar.a) && e77.i(this.b, uoeVar.b) && e77.i(this.c, uoeVar.c) && e77.i(this.d, uoeVar.d) && e77.i(this.e, uoeVar.e) && e77.i(this.f, uoeVar.f) && this.g == uoeVar.g && this.h == uoeVar.h && this.i == uoeVar.i && this.j.equals(uoeVar.j) && e77.i(this.k, uoeVar.k) && e77.i(this.l, uoeVar.l);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iF = bjb.f(tb2.d(tb2.d(bjb.b(this.g, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.h), 31, this.i), 31, this.j);
        String str4 = this.k;
        int iHashCode3 = (iF + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.l;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SharedList(id=", this.a, ", name=", this.b, ", ownerSlug=");
        tb2.A(sbT, this.c, ", ownerName=", this.d, ", ownerAvatarUrl=");
        tb2.A(sbT, this.e, ", description=", this.f, ", itemCount=");
        bvc.y(sbT, this.g, ", canAdd=", this.h, ", canRemove=");
        sbT.append(this.i);
        sbT.append(", posterUrls=");
        sbT.append(this.j);
        sbT.append(", kind=");
        return cg5.r(sbT, this.k, ", updatedAt=", this.l, ")");
    }
}
