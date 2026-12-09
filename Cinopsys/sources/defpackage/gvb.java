package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gvb {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final et5 e;
    public final et5 f;
    public final et5 g;
    public final et5 h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public gvb(int i, int i2, int i3, int i4, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, boolean z, boolean z2, boolean z3) {
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        et5Var4.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = et5Var;
        this.f = et5Var2;
        this.g = et5Var3;
        this.h = et5Var4;
        this.i = z;
        this.j = z2;
        this.k = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gvb)) {
            return false;
        }
        gvb gvbVar = (gvb) obj;
        return this.a == gvbVar.a && this.b == gvbVar.b && this.c == gvbVar.c && this.d == gvbVar.d && e77.i(this.e, gvbVar.e) && e77.i(this.f, gvbVar.f) && e77.i(this.g, gvbVar.g) && e77.i(this.h, gvbVar.h) && this.i == gvbVar.i && this.j == gvbVar.j && this.k == gvbVar.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + tb2.d(tb2.d(fk2.c(fk2.c(fk2.c(fk2.c(bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ProfileIdentityCounts(followers=", ", following=", ", friends=");
        lra.B(sbS, this.c, ", requests=", this.d, ", onFollowersClick=");
        ee6.s(sbS, this.e, ", onFollowingClick=", this.f, ", onFriendsClick=");
        ee6.s(sbS, this.g, ", onRequestsClick=", this.h, ", showFollowers=");
        ee6.t(sbS, this.i, ", showFollowing=", this.j, ", showFriends=");
        return lra.r(sbS, this.k, ")");
    }
}
