package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u37 {
    public final boolean a;
    public final int b;
    public final boolean c;

    public u37(int i, boolean z, boolean z2) {
        this.a = z;
        this.b = i;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u37)) {
            return false;
        }
        u37 u37Var = (u37) obj;
        return this.a == u37Var.a && this.b == u37Var.b && this.c == u37Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.b(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstantSyncState(instantSyncEnabled=");
        sb.append(this.a);
        sb.append(", queueCount=");
        sb.append(this.b);
        sb.append(", online=");
        return lra.r(sb, this.c, ")");
    }
}
