package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hy7 implements gz7 {
    public final z68 a;

    public hy7(z68 z68Var) {
        this.a = z68Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hy7) && this.a == ((hy7) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RetryTab(filter=" + this.a + ")";
    }
}
