package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fg0 implements gg0 {
    public final ji3 a;

    public fg0(ji3 ji3Var) {
        this.a = ji3Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fg0) && this.a == ((fg0) obj).a;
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
