package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z38 {
    public static final y38 Companion = new y38();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final Integer g;

    public /* synthetic */ z38(int i, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i & 31)) {
            n7b.c0(i, 31, x38.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num2;
        }
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z38)) {
            return false;
        }
        z38 z38Var = (z38) obj;
        return e77.i(this.a, z38Var.a) && e77.i(this.b, z38Var.b) && e77.i(this.c, z38Var.c) && e77.i(this.d, z38Var.d) && e77.i(this.e, z38Var.e) && e77.i(this.f, z38Var.f) && e77.i(this.g, z38Var.g);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Integer num = this.f;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ListItemPayload(listLocalId=", this.a, ", listBackendId=", this.b, ", listSlug=");
        tb2.A(sbT, this.c, ", mediaType=", this.d, ", backendId=");
        b3.v(this.f, this.e, ", seasonNumber=", ", episodeNumber=", sbT);
        return fk2.n(sbT, this.g, ")");
    }

    public z38(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = num;
        this.g = num2;
    }

    public /* synthetic */ z38(String str, String str2, String str3, String str4, String str5) {
        this(null, null, str, str2, str3, str4, str5);
    }
}
