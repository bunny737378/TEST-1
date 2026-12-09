package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n49 {
    public static final m49 Companion = new m49();
    public final vm8 a;
    public final vm8 b;
    public final Float c;

    public /* synthetic */ n49(int i, vm8 vm8Var, vm8 vm8Var2, Float f) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = vm8Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vm8Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n49)) {
            return false;
        }
        n49 n49Var = (n49) obj;
        return e77.i(this.a, n49Var.a) && e77.i(this.b, n49Var.b) && e77.i(this.c, n49Var.c);
    }

    public final int hashCode() {
        vm8 vm8Var = this.a;
        int iHashCode = (vm8Var == null ? 0 : vm8Var.hashCode()) * 31;
        vm8 vm8Var2 = this.b;
        int iHashCode2 = (iHashCode + (vm8Var2 == null ? 0 : vm8Var2.hashCode())) * 31;
        Float f = this.c;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistScrobbleRequest(movie=" + this.a + ", show=" + this.b + ", progress=" + this.c + ")";
    }

    public n49(vm8 vm8Var, vm8 vm8Var2, Float f, int i) {
        vm8Var = (i & 1) != 0 ? null : vm8Var;
        vm8Var2 = (i & 2) != 0 ? null : vm8Var2;
        this.a = vm8Var;
        this.b = vm8Var2;
        this.c = f;
    }
}
