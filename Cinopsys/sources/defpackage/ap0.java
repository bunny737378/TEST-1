package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ap0 extends ze3 {
    public final int a;
    public final boolean b;
    public final boolean c;

    public ap0(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ze3) {
            ap0 ap0Var = (ap0) ((ze3) obj);
            if (this.a == ap0Var.a && this.b == ap0Var.b && this.c == ap0Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ (this.b ? 1231 : 1237)) * 1000003) ^ (this.c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfilingTrigger{trigger=");
        sb.append(this.a);
        sb.append(", isHeapDumpCollectionEnabled=");
        sb.append(this.b);
        sb.append(", wasHeapDumpGenerated=");
        return lra.r(sb, this.c, "}");
    }
}
