package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zhb extends aib {
    public final sh9 a;

    public zhb(sh9 sh9Var) {
        sh9Var.getClass();
        this.a = sh9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zhb) && this.a == ((zhb) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Swiping(targetTab=" + this.a + ")";
    }
}
