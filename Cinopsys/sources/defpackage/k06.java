package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k06 implements m06 {
    public final n06 a;

    public k06(n06 n06Var) {
        this.a = n06Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof k06) && this.a == ((k06) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Fallback(reason=" + this.a + ")";
    }
}
