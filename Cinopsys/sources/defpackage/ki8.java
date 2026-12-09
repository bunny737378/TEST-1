package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ki8 {
    public final lw3 a;
    public final mx3 b;
    public final boolean c;
    public final ze d;
    public final boolean e;
    public final boolean f;
    public final mx6 g;
    public final boolean h;
    public final String i;
    public final String j;
    public final boolean k;

    public /* synthetic */ ki8(lw3 lw3Var, mx3 mx3Var, boolean z, ze zeVar, boolean z2, boolean z3, int i) {
        this((i & 1) != 0 ? lw3.t : lw3Var, (i & 2) != 0 ? mx3.t : mx3Var, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : zeVar, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, ayc.W(x73.q, x73.t), false, null, null, false);
    }

    public static ki8 a(ki8 ki8Var, mx6 mx6Var, boolean z, String str, String str2, boolean z2, int i) {
        lw3 lw3Var = ki8Var.a;
        mx3 mx3Var = ki8Var.b;
        boolean z3 = ki8Var.c;
        ze zeVar = ki8Var.d;
        boolean z4 = ki8Var.e;
        boolean z5 = ki8Var.f;
        if ((i & 64) != 0) {
            mx6Var = ki8Var.g;
        }
        mx6 mx6Var2 = mx6Var;
        if ((i & 128) != 0) {
            z = ki8Var.h;
        }
        boolean z6 = z;
        String str3 = (i & 256) != 0 ? ki8Var.i : str;
        String str4 = (i & 512) != 0 ? ki8Var.j : str2;
        boolean z7 = (i & 1024) != 0 ? ki8Var.k : z2;
        ki8Var.getClass();
        lw3Var.getClass();
        mx3Var.getClass();
        mx6Var2.getClass();
        return new ki8(lw3Var, mx3Var, z3, zeVar, z4, z5, mx6Var2, z6, str3, str4, z7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ki8)) {
            return false;
        }
        ki8 ki8Var = (ki8) obj;
        return this.a == ki8Var.a && this.b == ki8Var.b && this.c == ki8Var.c && e77.i(this.d, ki8Var.d) && this.e == ki8Var.e && this.f == ki8Var.f && e77.i(this.g, ki8Var.g) && this.h == ki8Var.h && e77.i(this.i, ki8Var.i) && e77.i(this.j, ki8Var.j) && this.k == ki8Var.k;
    }

    public final int hashCode() {
        int iD = tb2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        ze zeVar = this.d;
        int iD2 = tb2.d(fk2.d(this.g, tb2.d(tb2.d((iD + (zeVar == null ? 0 : zeVar.hashCode())) * 31, 31, this.e), 31, this.f), 31), 31, this.h);
        String str = this.i;
        int iHashCode = (iD2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        return Boolean.hashCode(this.k) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MainUiState(defaultBottomTab=");
        sb.append(this.a);
        sb.append(", defaultMediaTab=");
        sb.append(this.b);
        sb.append(", appReady=");
        sb.append(this.c);
        sb.append(", activeCheckIn=");
        sb.append(this.d);
        sb.append(", isCancellingCheckIn=");
        ee6.t(sb, this.e, ", showCancelConfirmation=", this.f, ", contentTabs=");
        b3.w(sb, this.g, ", isLoggedIn=", this.h, ", userAvatarUrl=");
        tb2.A(sb, this.i, ", userInitial=", this.j, ", isSyncRunning=");
        return lra.r(sb, this.k, ")");
    }

    public ki8(lw3 lw3Var, mx3 mx3Var, boolean z, ze zeVar, boolean z2, boolean z3, mx6 mx6Var, boolean z4, String str, String str2, boolean z5) {
        lw3Var.getClass();
        mx3Var.getClass();
        mx6Var.getClass();
        this.a = lw3Var;
        this.b = mx3Var;
        this.c = z;
        this.d = zeVar;
        this.e = z2;
        this.f = z3;
        this.g = mx6Var;
        this.h = z4;
        this.i = str;
        this.j = str2;
        this.k = z5;
    }
}
