package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g79 {
    public static final f79 Companion = new f79();
    public static final zj7[] i = {null, null, null, null, null, null, null, e77.H(ip7.t, new d79(0))};
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final zs8 g;
    public final List h;

    public /* synthetic */ g79(int i2, String str, Integer num, String str2, Integer num2, String str3, String str4, zs8 zs8Var, List list) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = num2;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = zs8Var;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = list;
        }
    }

    public final zs8 a() {
        return this.g;
    }

    public final List b() {
        return this.h;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g79)) {
            return false;
        }
        g79 g79Var = (g79) obj;
        return e77.i(this.a, g79Var.a) && e77.i(this.b, g79Var.b) && e77.i(this.c, g79Var.c) && e77.i(this.d, g79Var.d) && e77.i(this.e, g79Var.e) && e77.i(this.f, g79Var.f) && e77.i(this.g, g79Var.g) && e77.i(this.h, g79Var.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zs8 zs8Var = this.g;
        int iHashCode7 = (iHashCode6 + (zs8Var == null ? 0 : zs8Var.hashCode())) * 31;
        List list = this.h;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MdblistTmdbShow(title=", this.a, ", year=", this.b, ", status=");
        b3.v(this.d, this.c, ", runtime=", ", released=", sbO);
        tb2.A(sbO, this.e, ", certification=", this.f, ", ids=");
        sbO.append(this.g);
        sbO.append(", seasons=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
