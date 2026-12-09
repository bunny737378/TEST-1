package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fw1 {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public /* synthetic */ fw1(int i, String str, String str2, boolean z, boolean z2) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? true : z2, false, false);
    }

    public static fw1 a(fw1 fw1Var, boolean z, boolean z2, int i) {
        String str = fw1Var.a;
        String str2 = fw1Var.b;
        boolean z3 = (i & 4) != 0 ? fw1Var.c : false;
        boolean z4 = (i & 8) != 0 ? fw1Var.d : false;
        if ((i & 16) != 0) {
            z = fw1Var.e;
        }
        boolean z5 = z;
        if ((i & 32) != 0) {
            z2 = fw1Var.f;
        }
        fw1Var.getClass();
        return new fw1(str, str2, z3, z4, z5, z2);
    }

    public final String b() {
        return this.a;
    }

    public final boolean c() {
        return this.d;
    }

    public final boolean d() {
        return this.c;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fw1)) {
            return false;
        }
        fw1 fw1Var = (fw1) obj;
        return e77.i(this.a, fw1Var.a) && e77.i(this.b, fw1Var.b) && this.c == fw1Var.c && this.d == fw1Var.d && this.e == fw1Var.e && this.f == fw1Var.f;
    }

    public final boolean f() {
        return this.e || this.f;
    }

    public final boolean g() {
        return this.f;
    }

    public final boolean h() {
        return this.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return Boolean.hashCode(this.f) + tb2.d(tb2.d(tb2.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("CalendarPaginationState(earliestDate=", this.a, ", latestDate=", this.b, ", hasMorePast=");
        ee6.t(sbT, this.c, ", hasMoreFuture=", this.d, ", isLoadingPast=");
        return lra.s(sbT, this.e, ", isLoadingFuture=", this.f, ")");
    }

    public fw1(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
    }
}
