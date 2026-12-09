package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tp0 extends kf3 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;

    public tp0(int i, int i2, String str, boolean z) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kf3) {
            tp0 tp0Var = (tp0) ((kf3) obj);
            if (this.a.equals(tp0Var.a) && this.b == tp0Var.b && this.c == tp0Var.c && this.d == tp0Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ (this.d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProcessDetails{processName=");
        sb.append(this.a);
        sb.append(", pid=");
        sb.append(this.b);
        sb.append(", importance=");
        sb.append(this.c);
        sb.append(", defaultProcess=");
        return lra.r(sb, this.d, "}");
    }
}
