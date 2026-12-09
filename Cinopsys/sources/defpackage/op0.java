package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class op0 extends gf3 {
    public final String a;
    public final String b;
    public final long c;

    public op0(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gf3) {
            op0 op0Var = (op0) ((gf3) obj);
            if (this.a.equals(op0Var.a) && this.b.equals(op0Var.b) && this.c == op0Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Signal{name=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", address=");
        return cg5.q(sb, this.c, "}");
    }
}
