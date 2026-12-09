package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yq0 {
    public final long a;
    public final pr0 b;
    public final iq0 c;

    public yq0(long j, pr0 pr0Var, iq0 iq0Var) {
        this.a = j;
        this.b = pr0Var;
        this.c = iq0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yq0)) {
            return false;
        }
        yq0 yq0Var = (yq0) obj;
        return this.a == yq0Var.a && this.b.equals(yq0Var.b) && this.c.equals(yq0Var.c);
    }

    public final int hashCode() {
        long j = this.a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
