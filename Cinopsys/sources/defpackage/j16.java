package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j16 {
    public static final j16 c = new j16(false, null);
    public static final j16 d = new j16(true, null);
    public final boolean a;
    public final i16 b;

    public j16(boolean z, i16 i16Var) {
        this.a = z;
        this.b = i16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j16)) {
            return false;
        }
        j16 j16Var = (j16) obj;
        return this.a == j16Var.a && e77.i(this.b, j16Var.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        i16 i16Var = this.b;
        return iHashCode + (i16Var == null ? 0 : i16Var.hashCode());
    }

    public final String toString() {
        return "GlassRuntimeSourceState(hasDrawableSource=" + this.a + ", snapshot=" + this.b + ")";
    }
}
