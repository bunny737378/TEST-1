package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e28 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final boolean i;
    public final boolean j;
    public final String k;
    public final String l;
    public final boolean m;
    public final String n;
    public final String o;
    public final String p;
    public final int q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public final String u;
    public final String v;
    public final boolean w;
    public final j38 x;
    public final boolean y;
    public final boolean z;

    public /* synthetic */ e28(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, boolean z, boolean z2, String str8, String str9, boolean z3, String str10, String str11, String str12, int i2, int i3, boolean z4, boolean z5, String str13, String str14, boolean z6, boolean z7, int i4) {
        this(str, str2, str3, str4, str5, str6, str7, i, z, (i4 & 512) != 0 ? false : z2, str8, str9, (i4 & 4096) != 0 ? false : z3, (i4 & 8192) != 0 ? null : str10, str11, str12, (65536 & i4) != 0 ? 0 : i2, (131072 & i4) != 0 ? 0 : i3, (262144 & i4) != 0 ? true : z4, (524288 & i4) != 0 ? false : z5, (1048576 & i4) != 0 ? null : str13, (2097152 & i4) != 0 ? null : str14, (4194304 & i4) != 0 ? false : z6, null, (16777216 & i4) != 0 ? false : z7, (i4 & 33554432) != 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e28)) {
            return false;
        }
        e28 e28Var = (e28) obj;
        return e77.i(this.a, e28Var.a) && e77.i(this.b, e28Var.b) && e77.i(this.c, e28Var.c) && e77.i(this.d, e28Var.d) && e77.i(this.e, e28Var.e) && e77.i(this.f, e28Var.f) && e77.i(this.g, e28Var.g) && this.h == e28Var.h && this.i == e28Var.i && this.j == e28Var.j && e77.i(this.k, e28Var.k) && e77.i(this.l, e28Var.l) && this.m == e28Var.m && e77.i(this.n, e28Var.n) && e77.i(this.o, e28Var.o) && e77.i(this.p, e28Var.p) && this.q == e28Var.q && this.r == e28Var.r && this.s == e28Var.s && this.t == e28Var.t && e77.i(this.u, e28Var.u) && e77.i(this.v, e28Var.v) && this.w == e28Var.w && e77.i(this.x, e28Var.x) && this.y == e28Var.y && this.z == e28Var.z;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iE = bjb.e((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.d);
        String str4 = this.e;
        int iHashCode3 = (iE + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iD = tb2.d(tb2.d(bjb.b(this.h, (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31, this.i), 31, this.j);
        String str7 = this.k;
        int iHashCode5 = (iD + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.l;
        int iD2 = tb2.d((iHashCode5 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.m);
        String str9 = this.n;
        int iHashCode6 = (iD2 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.o;
        int iHashCode7 = (iHashCode6 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.p;
        int iD3 = tb2.d(tb2.d(bjb.b(this.r, bjb.b(this.q, (iHashCode7 + (str11 == null ? 0 : str11.hashCode())) * 31, 31), 31), 31, this.s), 31, this.t);
        String str12 = this.u;
        int iHashCode8 = (iD3 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.v;
        int iD4 = tb2.d((iHashCode8 + (str13 == null ? 0 : str13.hashCode())) * 31, 31, this.w);
        j38 j38Var = this.x;
        return Boolean.hashCode(this.z) + tb2.d((iD4 + (j38Var != null ? j38Var.hashCode() : 0)) * 31, 31, this.y);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ListDetailsInfo(localId=", this.a, ", backendId=", this.b, ", slug=");
        tb2.A(sbT, this.c, ", name=", this.d, ", description=");
        tb2.A(sbT, this.e, ", privacy=", this.f, ", shareLink=");
        cg5.w(this.h, this.g, ", itemCount=", ", isOwnList=", sbT);
        ee6.t(sbT, this.i, ", isOfficial=", this.j, ", ownerUsername=");
        tb2.A(sbT, this.k, ", ownerAvatarUrl=", this.l, ", ownerVip=");
        bjb.A(", ownerSlug=", this.n, ", createdAt=", sbT, this.m);
        tb2.A(sbT, this.o, ", updatedAt=", this.p, ", likes=");
        lra.B(sbT, this.q, ", commentCount=", this.r, ", allowComments=");
        ee6.t(sbT, this.s, ", displayNumbers=", this.t, ", sortBy=");
        tb2.A(sbT, this.u, ", sortHow=", this.v, ", isDynamic=");
        sbT.append(this.w);
        sbT.append(", dynamic=");
        sbT.append(this.x);
        sbT.append(", showProgress=");
        return lra.s(sbT, this.y, ", likeable=", this.z, ")");
    }

    public e28(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, boolean z, boolean z2, String str8, String str9, boolean z3, String str10, String str11, String str12, int i2, int i3, boolean z4, boolean z5, String str13, String str14, boolean z6, j38 j38Var, boolean z7, boolean z8) {
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = i;
        this.i = z;
        this.j = z2;
        this.k = str8;
        this.l = str9;
        this.m = z3;
        this.n = str10;
        this.o = str11;
        this.p = str12;
        this.q = i2;
        this.r = i3;
        this.s = z4;
        this.t = z5;
        this.u = str13;
        this.v = str14;
        this.w = z6;
        this.x = j38Var;
        this.y = z7;
        this.z = z8;
    }
}
