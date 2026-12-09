package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fw3 extends iw3 {
    public final th9 a;

    public fw3(th9 th9Var) {
        this.a = th9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fw3) && this.a == ((fw3) obj).a;
    }

    public final int hashCode() {
        th9 th9Var = this.a;
        if (th9Var == null) {
            return 0;
        }
        return th9Var.hashCode();
    }

    public final String toString() {
        return "Search(subTab=" + this.a + ")";
    }
}
