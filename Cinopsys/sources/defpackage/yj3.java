package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yj3 {
    public final boolean a;
    public final nj3 b;
    public final List c;
    public final tdb d;
    public final deb e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final za8 j;
    public final za8 k;
    public final String l;
    public final String m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final x68 v;
    public final m58 w;
    public final String x;

    public yj3(boolean z, nj3 nj3Var, List list, tdb tdbVar, deb debVar, boolean z2, boolean z3, boolean z4, boolean z5, za8 za8Var, za8 za8Var2, String str, String str2, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, x68 x68Var, m58 m58Var, String str3) {
        debVar.getClass();
        this.a = z;
        this.b = nj3Var;
        this.c = list;
        this.d = tdbVar;
        this.e = debVar;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = za8Var;
        this.k = za8Var2;
        this.l = str;
        this.m = str2;
        this.n = z6;
        this.o = z7;
        this.p = z8;
        this.q = z9;
        this.r = z10;
        this.s = z11;
        this.t = z12;
        this.u = z13;
        this.v = x68Var;
        this.w = m58Var;
        this.x = str3;
    }

    public static yj3 a(yj3 yj3Var, boolean z, nj3 nj3Var, List list, tdb tdbVar, deb debVar, boolean z2, boolean z3, boolean z4, boolean z5, za8 za8Var, za8 za8Var2, String str, String str2, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, x68 x68Var, m58 m58Var, String str3, int i) {
        boolean z14 = (i & 1) != 0 ? yj3Var.a : z;
        nj3 nj3Var2 = (i & 2) != 0 ? yj3Var.b : nj3Var;
        List list2 = (i & 4) != 0 ? yj3Var.c : list;
        tdb tdbVar2 = (i & 8) != 0 ? yj3Var.d : tdbVar;
        deb debVar2 = (i & 16) != 0 ? yj3Var.e : debVar;
        if ((i & 32) != 0) {
            yj3Var.getClass();
        }
        boolean z15 = (i & 64) != 0 ? yj3Var.f : z2;
        boolean z16 = (i & 128) != 0 ? yj3Var.g : z3;
        boolean z17 = (i & 256) != 0 ? yj3Var.h : z4;
        boolean z18 = (i & 512) != 0 ? yj3Var.i : z5;
        za8 za8Var3 = (i & 1024) != 0 ? yj3Var.j : za8Var;
        za8 za8Var4 = (i & 2048) != 0 ? yj3Var.k : za8Var2;
        String str4 = (i & 4096) != 0 ? yj3Var.l : str;
        String str5 = (i & 8192) != 0 ? yj3Var.m : str2;
        boolean z19 = (i & 16384) != 0 ? yj3Var.n : z6;
        boolean z20 = (i & 32768) != 0 ? yj3Var.o : z7;
        boolean z21 = (i & 65536) != 0 ? yj3Var.p : z8;
        boolean z22 = (i & 131072) != 0 ? yj3Var.q : z9;
        boolean z23 = (i & 262144) != 0 ? yj3Var.r : z10;
        boolean z24 = (i & 524288) != 0 ? yj3Var.s : z11;
        boolean z25 = (i & 1048576) != 0 ? yj3Var.t : z12;
        boolean z26 = (i & 2097152) != 0 ? yj3Var.u : z13;
        x68 x68Var2 = (i & 4194304) != 0 ? yj3Var.v : x68Var;
        m58 m58Var2 = (i & 8388608) != 0 ? yj3Var.w : m58Var;
        String str6 = (i & 16777216) != 0 ? yj3Var.x : str3;
        yj3Var.getClass();
        list2.getClass();
        tdbVar2.getClass();
        debVar2.getClass();
        return new yj3(z14, nj3Var2, list2, tdbVar2, debVar2, z15, z16, z17, z18, za8Var3, za8Var4, str4, str5, z19, z20, z21, z22, z23, z24, z25, z26, x68Var2, m58Var2, str6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yj3)) {
            return false;
        }
        yj3 yj3Var = (yj3) obj;
        return this.a == yj3Var.a && e77.i(this.b, yj3Var.b) && this.c.equals(yj3Var.c) && this.d.equals(yj3Var.d) && e77.i(this.e, yj3Var.e) && this.f == yj3Var.f && this.g == yj3Var.g && this.h == yj3Var.h && this.i == yj3Var.i && e77.i(this.j, yj3Var.j) && e77.i(this.k, yj3Var.k) && e77.i(this.l, yj3Var.l) && e77.i(this.m, yj3Var.m) && this.n == yj3Var.n && this.o == yj3Var.o && this.p == yj3Var.p && this.q == yj3Var.q && this.r == yj3Var.r && this.s == yj3Var.s && this.t == yj3Var.t && this.u == yj3Var.u && this.v == yj3Var.v && this.w == yj3Var.w && e77.i(this.x, yj3Var.x);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        nj3 nj3Var = this.b;
        int iD = tb2.d(tb2.d(tb2.d(tb2.d((((this.e.hashCode() + fk2.f(this.d, bjb.f((iHashCode + (nj3Var == null ? 0 : nj3Var.hashCode())) * 31, 31, this.c), 31)) * 31) + 1237) * 31, 31, this.f), 31, this.g), 31, this.h), 31, this.i);
        za8 za8Var = this.j;
        int iHashCode2 = (iD + (za8Var == null ? 0 : za8Var.hashCode())) * 31;
        za8 za8Var2 = this.k;
        int iHashCode3 = (iHashCode2 + (za8Var2 == null ? 0 : za8Var2.hashCode())) * 31;
        String str = this.l;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.m;
        int iHashCode5 = (this.w.hashCode() + ((this.v.hashCode() + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, this.u)) * 31)) * 31;
        String str3 = this.x;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomListSheetState(isVisible=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", lists=");
        sb.append(this.c);
        sb.append(", listPreviews=");
        sb.append(this.d);
        sb.append(", listMemberships=");
        sb.append(this.e);
        sb.append(", isLoading=false, isCreatingList=");
        sb.append(this.f);
        sb.append(", isUpdatingList=");
        ee6.t(sb, this.g, ", isDeletingList=", this.h, ", showCreateDialog=");
        sb.append(this.i);
        sb.append(", editingList=");
        sb.append(this.j);
        sb.append(", deleteConfirmation=");
        sb.append(this.k);
        sb.append(", errorMessage=");
        sb.append(this.l);
        sb.append(", successMessage=");
        bvc.x(this.m, ", isLoggedIn=", ", supportsRichListMetadata=", sb, this.n);
        ee6.t(sb, this.o, ", supportsListDescription=", this.p, ", supportsLinkPrivacy=");
        ee6.t(sb, this.q, ", supportsDisplayNumbers=", this.r, ", supportsCreateList=");
        ee6.t(sb, this.s, ", supportsDeleteList=", this.t, ", asksListTitleType=");
        sb.append(this.u);
        sb.append(", suggestedTitleType=");
        sb.append(this.v);
        sb.append(", newListPrivacy=");
        sb.append(this.w);
        sb.append(", deletedListId=");
        sb.append(this.x);
        sb.append(")");
        return sb.toString();
    }
}
