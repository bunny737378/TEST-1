package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z48 {
    public static final y48 Companion = new y48();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public /* synthetic */ z48(int i, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, String str6, boolean z3, boolean z4, boolean z5) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, x48.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = "private";
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
        if ((i & 32) == 0) {
            this.f = true;
        } else {
            this.f = z2;
        }
        if ((i & 64) == 0) {
            this.g = "rank";
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = "asc";
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = false;
        } else {
            this.i = z3;
        }
        if ((i & 512) == 0) {
            this.j = false;
        } else {
            this.j = z4;
        }
        if ((i & 1024) == 0) {
            this.k = false;
        } else {
            this.k = z5;
        }
    }

    public final boolean a() {
        return this.f;
    }

    public final String b() {
        return this.c;
    }

    public final boolean c() {
        return this.j;
    }

    public final boolean d() {
        return this.e;
    }

    public final boolean e() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z48)) {
            return false;
        }
        z48 z48Var = (z48) obj;
        return e77.i(this.a, z48Var.a) && e77.i(this.b, z48Var.b) && e77.i(this.c, z48Var.c) && e77.i(this.d, z48Var.d) && this.e == z48Var.e && this.f == z48Var.f && e77.i(this.g, z48Var.g) && e77.i(this.h, z48Var.h) && this.i == z48Var.i && this.j == z48Var.j && this.k == z48Var.k;
    }

    public final String f() {
        return this.a;
    }

    public final String g() {
        return this.b;
    }

    public final String h() {
        return this.d;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Boolean.hashCode(this.k) + tb2.d(tb2.d(bjb.e(bjb.e(tb2.d(tb2.d(bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
    }

    public final String i() {
        return this.g;
    }

    public final String j() {
        return this.h;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ListMetadataPayload(localId=", this.a, ", name=", this.b, ", description=");
        tb2.A(sbT, this.c, ", privacy=", this.d, ", displayNumbers=");
        ee6.t(sbT, this.e, ", allowComments=", this.f, ", sortBy=");
        tb2.A(sbT, this.g, ", sortHow=", this.h, ", allowCommentsChanged=");
        ee6.t(sbT, this.i, ", descriptionChanged=", this.j, ", displayNumbersChanged=");
        return lra.r(sbT, this.k, ")");
    }

    public z48(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, String str6, boolean z3, boolean z4, boolean z5) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = z2;
        this.g = str5;
        this.h = str6;
        this.i = z3;
        this.j = z4;
        this.k = z5;
    }

    public /* synthetic */ z48(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, String str6) {
        this(str, str2, str3, str4, z, z2, str5, str6, false, false, false);
    }
}
