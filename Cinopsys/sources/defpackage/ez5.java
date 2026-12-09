package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ez5 {
    public final long a;
    public final bz5 b;

    public ez5(long j, bz5 bz5Var) {
        bz5Var.getClass();
        this.a = j;
        this.b = bz5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ez5)) {
            return false;
        }
        ez5 ez5Var = (ez5) obj;
        return this.a == ez5Var.a && e77.i(this.b, ez5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "GlassInteractionSlot(revision=" + this.a + ", response=" + this.b + ")";
    }
}
