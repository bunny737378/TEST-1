package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ru6 implements tu6 {
    public final ji3 a;

    public ru6(ji3 ji3Var) {
        this.a = ji3Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ru6) && this.a == ((ru6) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Error(failure=" + this.a + ")";
    }
}
