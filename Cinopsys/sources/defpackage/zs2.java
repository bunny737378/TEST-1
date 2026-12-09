package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zs2 implements it2 {
    public final long a;
    public final iyc b;

    public zs2(long j, iyc iycVar) {
        this.a = j;
        this.b = iycVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs2)) {
            return false;
        }
        zs2 zs2Var = (zs2) obj;
        return this.a == zs2Var.a && this.b == zs2Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SetReaction(commentId=" + this.a + ", type=" + this.b + ")";
    }
}
