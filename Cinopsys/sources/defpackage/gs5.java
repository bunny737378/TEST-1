package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gs5 {
    public final boolean a;
    public final boolean b;

    public gs5(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static gs5 a(gs5 gs5Var, boolean z) {
        boolean z2 = gs5Var.b;
        gs5Var.getClass();
        return new gs5(z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gs5)) {
            return false;
        }
        gs5 gs5Var = (gs5) obj;
        return this.a == gs5Var.a && this.b == gs5Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RailFlags(isLoading=" + this.a + ", hasAnyFollowing=" + this.b + ")";
    }

    public /* synthetic */ gs5() {
        this(false, true);
    }
}
