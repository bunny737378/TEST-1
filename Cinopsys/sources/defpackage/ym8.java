package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ym8 {
    public static final xm8 Companion = new xm8();
    public final vm8 a;
    public final vm8 b;
    public final String c;

    public /* synthetic */ ym8(int i, vm8 vm8Var, vm8 vm8Var2, String str) {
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
            this.c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym8)) {
            return false;
        }
        ym8 ym8Var = (ym8) obj;
        return e77.i(this.a, ym8Var.a) && e77.i(this.b, ym8Var.b) && e77.i(this.c, ym8Var.c);
    }

    public final int hashCode() {
        vm8 vm8Var = this.a;
        int iHashCode = (vm8Var == null ? 0 : vm8Var.hashCode()) * 31;
        vm8 vm8Var2 = this.b;
        int iHashCode2 = (iHashCode + (vm8Var2 == null ? 0 : vm8Var2.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistCheckInRequest(movie=");
        sb.append(this.a);
        sb.append(", show=");
        sb.append(this.b);
        sb.append(", message=");
        return tb2.q(sb, this.c, ")");
    }

    public ym8(vm8 vm8Var, vm8 vm8Var2, String str, int i) {
        vm8Var = (i & 1) != 0 ? null : vm8Var;
        vm8Var2 = (i & 2) != 0 ? null : vm8Var2;
        this.a = vm8Var;
        this.b = vm8Var2;
        this.c = str;
    }
}
