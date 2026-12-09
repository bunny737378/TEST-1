package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yi3 {
    public static final xi3 Companion = new xi3();
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final String k;
    public final String l;
    public final int m;
    public final String n;
    public final String o;

    public /* synthetic */ yi3(int i, String str, String str2, Integer num, String str3, String str4, String str5, String str6, boolean z, boolean z2, String str7, String str8, String str9, int i2, String str10, String str11) {
        if (24593 != (i & 24593)) {
            n7b.c0(i, 24593, wi3.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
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
            this.g = "private";
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = false;
        } else {
            this.h = z;
        }
        if ((i & 256) == 0) {
            this.i = true;
        } else {
            this.i = z2;
        }
        if ((i & 512) == 0) {
            this.j = "rank";
        } else {
            this.j = str7;
        }
        if ((i & 1024) == 0) {
            this.k = "asc";
        } else {
            this.k = str8;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str9;
        }
        if ((i & 4096) == 0) {
            this.m = 0;
        } else {
            this.m = i2;
        }
        this.n = str10;
        this.o = str11;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        Integer num = this.c;
        if (num != null) {
            return String.valueOf(num.intValue());
        }
        return null;
    }

    public final String c() {
        return this.l;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi3)) {
            return false;
        }
        yi3 yi3Var = (yi3) obj;
        return e77.i(this.a, yi3Var.a) && e77.i(this.b, yi3Var.b) && e77.i(this.c, yi3Var.c) && e77.i(this.d, yi3Var.d) && e77.i(this.e, yi3Var.e) && e77.i(this.f, yi3Var.f) && e77.i(this.g, yi3Var.g) && this.h == yi3Var.h && this.i == yi3Var.i && e77.i(this.j, yi3Var.j) && e77.i(this.k, yi3Var.k) && e77.i(this.l, yi3Var.l) && this.m == yi3Var.m && e77.i(this.n, yi3Var.n) && e77.i(this.o, yi3Var.o);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iE = bjb.e((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        int iE2 = bjb.e(bjb.e(tb2.d(tb2.d(bjb.e((iE + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k);
        String str4 = this.l;
        return this.o.hashCode() + bjb.e(bjb.b(this.m, (iE2 + (str4 != null ? str4.hashCode() : 0)) * 31, 31), 31, this.n);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("CustomListBackup(localId=", this.a, ", backendId=", this.b, ", traktId=");
        fk2.v(this.c, ", slug=", this.d, ", name=", sbT);
        tb2.A(sbT, this.e, ", description=", this.f, ", privacy=");
        bvc.x(this.g, ", displayNumbers=", ", allowComments=", sbT, this.h);
        bjb.A(", sortBy=", this.j, ", sortHow=", sbT, this.i);
        tb2.A(sbT, this.k, ", shareLink=", this.l, ", itemCount=");
        fk2.u(this.m, ", createdAt=", this.n, ", updatedAt=", sbT);
        return tb2.q(sbT, this.o, ")");
    }

    public yi3(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, String str7, String str8, String str9, int i, String str10, String str11) {
        str.getClass();
        str4.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str10.getClass();
        str11.getClass();
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = z;
        this.i = z2;
        this.j = str7;
        this.k = str8;
        this.l = str9;
        this.m = i;
        this.n = str10;
        this.o = str11;
    }
}
