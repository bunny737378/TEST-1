package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v1b implements w1b {
    public final float q;

    public v1b(float f) {
        this.q = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1b)) {
            return false;
        }
        return cf4.c(this.q, ((v1b) obj).q);
    }

    public final int hashCode() {
        return Float.hashCode(this.q);
    }

    @Override // defpackage.w1b
    public final int j(om7 om7Var, int i) {
        return om7Var.t.N0(this.q);
    }
}
