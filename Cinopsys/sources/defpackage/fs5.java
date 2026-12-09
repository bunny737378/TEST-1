package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fs5 {
    public final mx6 a;
    public final boolean b;
    public final boolean c;

    public fs5(mx6 mx6Var, boolean z, boolean z2) {
        mx6Var.getClass();
        this.a = mx6Var;
        this.b = z;
        this.c = z2;
    }

    public static fs5 a(fs5 fs5Var, boolean z) {
        mx6 mx6Var = fs5Var.a;
        boolean z2 = fs5Var.c;
        fs5Var.getClass();
        mx6Var.getClass();
        return new fs5(mx6Var, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs5)) {
            return false;
        }
        fs5 fs5Var = (fs5) obj;
        return e77.i(this.a, fs5Var.a) && this.b == fs5Var.b && this.c == fs5Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FriendActivityRailState(items=");
        sb.append(this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", hasAnyFollowing=");
        return lra.r(sb, this.c, ")");
    }

    public fs5() {
        this(dvf.t, false, true);
    }
}
