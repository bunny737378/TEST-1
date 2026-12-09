package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jbg {
    public final ls9 a;
    public final Integer b;

    public jbg(ls9 ls9Var, Integer num) {
        this.a = ls9Var;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jbg)) {
            return false;
        }
        jbg jbgVar = (jbg) obj;
        return e77.i(this.a, jbgVar.a) && e77.i(this.b, jbgVar.b);
    }

    public final int hashCode() {
        ls9 ls9Var = this.a;
        int iHashCode = (ls9Var == null ? 0 : ls9Var.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "StreakUiState(data=" + this.a + ", milestone=" + this.b + ")";
    }

    public /* synthetic */ jbg() {
        this(null, null);
    }
}
