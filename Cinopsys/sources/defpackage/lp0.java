package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class lp0 extends jf3 {
    public final List a;
    public final np0 b;
    public final ve3 c;
    public final af3 d;
    public final op0 e;
    public final List f;

    public lp0(List list, np0 np0Var, ve3 ve3Var, af3 af3Var, op0 op0Var, List list2) {
        this.a = list;
        this.b = np0Var;
        this.c = ve3Var;
        this.d = af3Var;
        this.e = op0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jf3)) {
            return false;
        }
        jf3 jf3Var = (jf3) obj;
        List list = this.a;
        if (list == null) {
            if (((lp0) jf3Var).a != null) {
                return false;
            }
        } else if (!list.equals(((lp0) jf3Var).a)) {
            return false;
        }
        np0 np0Var = this.b;
        if (np0Var == null) {
            if (((lp0) jf3Var).b != null) {
                return false;
            }
        } else if (!np0Var.equals(((lp0) jf3Var).b)) {
            return false;
        }
        ve3 ve3Var = this.c;
        if (ve3Var == null) {
            if (((lp0) jf3Var).c != null) {
                return false;
            }
        } else if (!ve3Var.equals(((lp0) jf3Var).c)) {
            return false;
        }
        af3 af3Var = this.d;
        if (af3Var == null) {
            if (((lp0) jf3Var).d != null) {
                return false;
            }
        } else if (!af3Var.equals(((lp0) jf3Var).d)) {
            return false;
        }
        lp0 lp0Var = (lp0) jf3Var;
        return this.e.equals(lp0Var.e) && this.f.equals(lp0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        np0 np0Var = this.b;
        int iHashCode2 = (iHashCode ^ (np0Var == null ? 0 : np0Var.hashCode())) * 1000003;
        ve3 ve3Var = this.c;
        int iHashCode3 = (iHashCode2 ^ (ve3Var == null ? 0 : ve3Var.hashCode())) * 1000003;
        af3 af3Var = this.d;
        return ((((iHashCode3 ^ (af3Var != null ? af3Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Execution{threads=");
        sb.append(this.a);
        sb.append(", exception=");
        sb.append(this.b);
        sb.append(", appExitInfo=");
        sb.append(this.c);
        sb.append(", profilingManagerInfo=");
        sb.append(this.d);
        sb.append(", signal=");
        sb.append(this.e);
        sb.append(", binaries=");
        return ee6.i("}", sb, this.f);
    }
}
