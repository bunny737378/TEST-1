package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class prd {
    public static final prd b = new prd(null);
    public final i64 a;

    public prd(i64 i64Var) {
        this.a = i64Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof prd) && e77.i(this.a, ((prd) obj).a);
    }

    public final int hashCode() {
        i64 i64Var = this.a;
        if (i64Var == null) {
            return 0;
        }
        return i64Var.hashCode();
    }

    public final String toString() {
        return "SdkSettings(diagnostics=" + this.a + ')';
    }
}
