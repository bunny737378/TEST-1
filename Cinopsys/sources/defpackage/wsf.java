package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wsf {
    public static final wsf c;
    public final s74 a;
    public final s74 b;

    static {
        k74 k74Var = k74.a;
        c = new wsf(k74Var, k74Var);
    }

    public wsf(s74 s74Var, s74 s74Var2) {
        this.a = s74Var;
        this.b = s74Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wsf)) {
            return false;
        }
        wsf wsfVar = (wsf) obj;
        return this.a.equals(wsfVar.a) && this.b.equals(wsfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ")";
    }
}
