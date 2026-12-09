package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mg3 {
    public static final lg3 Companion = new lg3();
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final String g;

    public /* synthetic */ mg3(int i, String str, String str2, String str3, boolean z, boolean z2, String str4, String str5) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, kg3.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "private";
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = true;
        } else {
            this.e = z2;
        }
        if ((i & 32) == 0) {
            this.f = "rank";
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = "asc";
        } else {
            this.g = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mg3)) {
            return false;
        }
        mg3 mg3Var = (mg3) obj;
        return e77.i(this.a, mg3Var.a) && e77.i(this.b, mg3Var.b) && e77.i(this.c, mg3Var.c) && this.d == mg3Var.d && this.e == mg3Var.e && e77.i(this.f, mg3Var.f) && e77.i(this.g, mg3Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.g.hashCode() + bjb.e(tb2.d(tb2.d(bjb.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("CreateListRequest(name=", this.a, ", description=", this.b, ", privacy=");
        bvc.x(this.c, ", displayNumbers=", ", allowComments=", sbT, this.d);
        bjb.A(", sortBy=", this.f, ", sortHow=", sbT, this.e);
        return tb2.q(sbT, this.g, ")");
    }

    public mg3(String str, String str2, String str3, boolean z, boolean z2, String str4, String str5) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = str4;
        this.g = str5;
    }
}
