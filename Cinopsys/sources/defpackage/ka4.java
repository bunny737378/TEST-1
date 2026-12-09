package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ka4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final Integer g;
    public final String h;
    public final String i;
    public final List j;

    public ka4(String str, String str2, String str3, String str4, String str5, int i, Integer num, String str6, String str7, List list) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.g = num;
        this.h = str6;
        this.i = str7;
        this.j = list;
    }

    public static ka4 a(ka4 ka4Var, String str, String str2, List list, int i) {
        String str3 = ka4Var.a;
        String str4 = ka4Var.b;
        String str5 = ka4Var.c;
        String str6 = ka4Var.d;
        String str7 = ka4Var.e;
        int i2 = ka4Var.f;
        Integer num = ka4Var.g;
        if ((i & 128) != 0) {
            str = ka4Var.h;
        }
        String str8 = str;
        if ((i & 256) != 0) {
            str2 = ka4Var.i;
        }
        String str9 = str2;
        if ((i & 512) != 0) {
            list = ka4Var.j;
        }
        List list2 = list;
        ka4Var.getClass();
        str3.getClass();
        str5.getClass();
        list2.getClass();
        return new ka4(str3, str4, str5, str6, str7, i2, num, str8, str9, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka4)) {
            return false;
        }
        ka4 ka4Var = (ka4) obj;
        return e77.i(this.a, ka4Var.a) && e77.i(this.b, ka4Var.b) && e77.i(this.c, ka4Var.c) && e77.i(this.d, ka4Var.d) && e77.i(this.e, ka4Var.e) && this.f == ka4Var.f && e77.i(this.g, ka4Var.g) && e77.i(this.h, ka4Var.h) && e77.i(this.i, ka4Var.i) && this.j.equals(ka4Var.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iE = bjb.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iB = bjb.b(this.f, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        Integer num = this.g;
        int iHashCode3 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        return this.j.hashCode() + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("DiscoverList(id=", this.a, ", slug=", this.b, ", name=");
        tb2.A(sbT, this.c, ", description=", this.d, ", privacy=");
        cg5.w(this.f, this.e, ", itemCount=", ", likes=", sbT);
        fk2.v(this.g, ", userUsername=", this.h, ", userSlug=", sbT);
        sbT.append(this.i);
        sbT.append(", posterUrls=");
        sbT.append(this.j);
        sbT.append(")");
        return sbT.toString();
    }
}
