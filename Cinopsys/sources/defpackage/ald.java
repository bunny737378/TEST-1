package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ald {
    public final String a;
    public final String b;
    public final String c;
    public final mx6 d;
    public final boolean e;
    public final mx6 f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final deb o;

    public ald(String str, String str2, String str3, mx6 mx6Var, boolean z, mx6 mx6Var2, boolean z2, boolean z3, boolean z4, boolean z5, int i, boolean z6, boolean z7, boolean z8, deb debVar) {
        mx6Var.getClass();
        mx6Var2.getClass();
        debVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = mx6Var;
        this.e = z;
        this.f = mx6Var2;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = z5;
        this.k = i;
        this.l = z6;
        this.m = z7;
        this.n = z8;
        this.o = debVar;
    }

    public static ald a(ald aldVar, String str, String str2, String str3, mx6 mx6Var, boolean z, mx6 mx6Var2, boolean z2, boolean z3, boolean z4, boolean z5, int i, boolean z6, boolean z7, boolean z8, deb debVar, int i2) {
        String str4 = (i2 & 1) != 0 ? aldVar.a : str;
        String str5 = (i2 & 2) != 0 ? aldVar.b : str2;
        String str6 = (i2 & 4) != 0 ? aldVar.c : str3;
        mx6 mx6Var3 = (i2 & 8) != 0 ? aldVar.d : mx6Var;
        boolean z9 = (i2 & 16) != 0 ? aldVar.e : z;
        mx6 mx6Var4 = (i2 & 32) != 0 ? aldVar.f : mx6Var2;
        boolean z10 = (i2 & 64) != 0 ? aldVar.g : z2;
        boolean z11 = (i2 & 128) != 0 ? aldVar.h : z3;
        boolean z12 = (i2 & 256) != 0 ? aldVar.i : z4;
        boolean z13 = (i2 & 512) != 0 ? aldVar.j : z5;
        int i3 = (i2 & 1024) != 0 ? aldVar.k : i;
        boolean z14 = (i2 & 2048) != 0 ? aldVar.l : z6;
        boolean z15 = (i2 & 4096) != 0 ? aldVar.m : z7;
        boolean z16 = (i2 & 8192) != 0 ? aldVar.n : z8;
        deb debVar2 = (i2 & 16384) != 0 ? aldVar.o : debVar;
        aldVar.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        debVar2.getClass();
        return new ald(str4, str5, str6, mx6Var3, z9, mx6Var4, z10, z11, z12, z13, i3, z14, z15, z16, debVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ald)) {
            return false;
        }
        ald aldVar = (ald) obj;
        return this.a.equals(aldVar.a) && this.b.equals(aldVar.b) && this.c.equals(aldVar.c) && e77.i(this.d, aldVar.d) && this.e == aldVar.e && e77.i(this.f, aldVar.f) && this.g == aldVar.g && this.h == aldVar.h && this.i == aldVar.i && this.j == aldVar.j && this.k == aldVar.k && this.l == aldVar.l && this.m == aldVar.m && this.n == aldVar.n && e77.i(this.o, aldVar.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + tb2.d(tb2.d(tb2.d(bjb.b(this.k, tb2.d(tb2.d(tb2.d(tb2.d(fk2.d(this.f, tb2.d(fk2.d(this.d, bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e), 31), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31), 31, this.l), 31, this.m), 31, this.n);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SavedFilterDetailUiState(localId=", this.a, ", name=", this.b, ", section=");
        sbT.append(this.c);
        sbT.append(", filterChips=");
        sbT.append(this.d);
        sbT.append(", isEditable=");
        sbT.append(this.e);
        sbT.append(", items=");
        sbT.append(this.f);
        sbT.append(", isLoading=");
        ee6.t(sbT, this.g, ", isLoadingMore=", this.h, ", isRefreshing=");
        ee6.t(sbT, this.i, ", hasMore=", this.j, ", totalItems=");
        bvc.y(sbT, this.k, ", error=", this.l, ", cantOpen=");
        ee6.t(sbT, this.m, ", notFound=", this.n, ", hiddenStatuses=");
        sbT.append(this.o);
        sbT.append(")");
        return sbT.toString();
    }
}
