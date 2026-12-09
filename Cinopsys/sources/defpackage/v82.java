package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v82 {
    public final ze a;
    public final ze b;
    public final u82 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final l82 l;
    public final yd9 m;

    public v82(ze zeVar, ze zeVar2, u82 u82Var, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, String str3, String str4, l82 l82Var, yd9 yd9Var) {
        this.a = zeVar;
        this.b = zeVar2;
        this.c = u82Var;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = str;
        this.i = str2;
        this.j = str3;
        this.k = str4;
        this.l = l82Var;
        this.m = yd9Var;
    }

    public static v82 a(v82 v82Var, ze zeVar, ze zeVar2, u82 u82Var, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, String str3, String str4, l82 l82Var, yd9 yd9Var, int i) {
        if ((i & 1) != 0) {
            zeVar = v82Var.a;
        }
        ze zeVar3 = zeVar;
        ze zeVar4 = (i & 2) != 0 ? v82Var.b : zeVar2;
        u82 u82Var2 = (i & 4) != 0 ? v82Var.c : u82Var;
        boolean z5 = (i & 8) != 0 ? v82Var.d : z;
        boolean z6 = (i & 16) != 0 ? v82Var.e : z2;
        boolean z7 = (i & 32) != 0 ? v82Var.f : z3;
        boolean z8 = (i & 64) != 0 ? v82Var.g : z4;
        String str5 = (i & 128) != 0 ? v82Var.h : str;
        String str6 = (i & 256) != 0 ? v82Var.i : str2;
        String str7 = (i & 512) != 0 ? v82Var.j : str3;
        String str8 = (i & 1024) != 0 ? v82Var.k : str4;
        l82 l82Var2 = (i & 2048) != 0 ? v82Var.l : l82Var;
        yd9 yd9Var2 = (i & 4096) != 0 ? v82Var.m : yd9Var;
        v82Var.getClass();
        str5.getClass();
        return new v82(zeVar3, zeVar4, u82Var2, z5, z6, z7, z8, str5, str6, str7, str8, l82Var2, yd9Var2);
    }

    public final d92 b(String str) {
        str.getClass();
        ze zeVar = this.a;
        if (zeVar == null) {
            return null;
        }
        Integer num = zeVar.k;
        Integer num2 = zeVar.l;
        if (ze.c(zeVar) || !zeVar.b() || !e77.i(zeVar.j, str) || num == null || num2 == null) {
            return null;
        }
        return new d92(num.intValue(), num2.intValue(), str);
    }

    public final boolean c(String str) {
        str.getClass();
        ze zeVar = this.a;
        return zeVar != null && e77.i(zeVar.b, str) && zeVar.d() && !ze.c(zeVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v82)) {
            return false;
        }
        v82 v82Var = (v82) obj;
        return e77.i(this.a, v82Var.a) && e77.i(this.b, v82Var.b) && e77.i(this.c, v82Var.c) && this.d == v82Var.d && this.e == v82Var.e && this.f == v82Var.f && this.g == v82Var.g && this.h.equals(v82Var.h) && e77.i(this.i, v82Var.i) && e77.i(this.j, v82Var.j) && e77.i(this.k, v82Var.k) && e77.i(this.l, v82Var.l) && e77.i(this.m, v82Var.m);
    }

    public final int hashCode() {
        ze zeVar = this.a;
        int iHashCode = (zeVar == null ? 0 : zeVar.hashCode()) * 31;
        ze zeVar2 = this.b;
        int iHashCode2 = (iHashCode + (zeVar2 == null ? 0 : zeVar2.hashCode())) * 31;
        u82 u82Var = this.c;
        int iE = bjb.e(tb2.d(tb2.d(tb2.d(tb2.d((iHashCode2 + (u82Var == null ? 0 : u82Var.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        String str = this.i;
        int iHashCode3 = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        l82 l82Var = this.l;
        int iHashCode6 = (iHashCode5 + (l82Var == null ? 0 : l82Var.hashCode())) * 31;
        yd9 yd9Var = this.m;
        return iHashCode6 + (yd9Var != null ? yd9Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CheckInUiState(activeCheckIn=");
        sb.append(this.a);
        sb.append(", shownCheckIn=");
        sb.append(this.b);
        sb.append(", pendingTarget=");
        sb.append(this.c);
        sb.append(", showCheckInSheet=");
        sb.append(this.d);
        sb.append(", showConflictSheet=");
        ee6.t(sb, this.e, ", showCancelSheet=", this.f, ", isCheckingIn=");
        bjb.A(", message=", this.h, ", defaultMessage=", sb, this.g);
        tb2.A(sb, this.i, ", existingCheckInTitle=", this.j, ", existingCheckInExpiresAt=");
        sb.append(this.k);
        sb.append(", remoteConflict=");
        sb.append(this.l);
        sb.append(", error=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }
}
