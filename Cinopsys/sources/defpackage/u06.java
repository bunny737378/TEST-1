package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u06 {
    public final v06 a;
    public final long b;

    public u06(v06 v06Var, long j) {
        v06Var.getClass();
        this.a = v06Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u06)) {
            return false;
        }
        u06 u06Var = (u06) obj;
        return this.a == u06Var.a && a57.b(this.b, u06Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GlassRetainedLayer(kind=" + this.a + ", size=" + a57.c(this.b) + ")";
    }
}
