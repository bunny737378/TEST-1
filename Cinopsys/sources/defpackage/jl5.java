package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jl5 {
    public final boolean a;
    public final mx6 b;
    public final mx6 c;
    public final sx6 d;
    public final il5 e;
    public final String f;

    public jl5(boolean z, mx6 mx6Var, mx6 mx6Var2, sx6 sx6Var, il5 il5Var, String str) {
        mx6Var.getClass();
        mx6Var2.getClass();
        sx6Var.getClass();
        this.a = z;
        this.b = mx6Var;
        this.c = mx6Var2;
        this.d = sx6Var;
        this.e = il5Var;
        this.f = str;
    }

    public static jl5 a(jl5 jl5Var, boolean z, mx6 mx6Var, mx6 mx6Var2, deb debVar, il5 il5Var, String str, int i) {
        if ((i & 1) != 0) {
            z = jl5Var.a;
        }
        boolean z2 = z;
        if ((i & 2) != 0) {
            mx6Var = jl5Var.b;
        }
        mx6 mx6Var3 = mx6Var;
        if ((i & 4) != 0) {
            mx6Var2 = jl5Var.c;
        }
        mx6 mx6Var4 = mx6Var2;
        sx6 sx6Var = debVar;
        if ((i & 8) != 0) {
            sx6Var = jl5Var.d;
        }
        sx6 sx6Var2 = sx6Var;
        if ((i & 16) != 0) {
            il5Var = jl5Var.e;
        }
        il5 il5Var2 = il5Var;
        if ((i & 32) != 0) {
            str = jl5Var.f;
        }
        jl5Var.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        sx6Var2.getClass();
        il5Var2.getClass();
        return new jl5(z2, mx6Var3, mx6Var4, sx6Var2, il5Var2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl5)) {
            return false;
        }
        jl5 jl5Var = (jl5) obj;
        return this.a == jl5Var.a && e77.i(this.b, jl5Var.b) && e77.i(this.c, jl5Var.c) && e77.i(this.d, jl5Var.d) && this.e == jl5Var.e && e77.i(this.f, jl5Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + fk2.d(this.c, fk2.d(this.b, Boolean.hashCode(this.a) * 31, 31), 31)) * 31)) * 31;
        String str = this.f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "FollowRequestsUiState(isLoading=" + this.a + ", incomingRequests=" + this.b + ", pendingRequests=" + this.c + ", processingRequestIds=" + this.d + ", selectedTab=" + this.e + ", error=" + this.f + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public jl5() {
        deb debVar = deb.v;
        il5 il5Var = il5.q;
        dvf dvfVar = dvf.t;
        this(true, dvfVar, dvfVar, debVar, il5Var, null);
    }
}
