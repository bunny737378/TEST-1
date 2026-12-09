package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nf6 implements bh6 {
    public final la4 a;

    public nf6(la4 la4Var) {
        this.a = la4Var;
    }

    public final la4 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof nf6) && this.a == ((nf6) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeListFilterType(filterType=" + this.a + ")";
    }
}
