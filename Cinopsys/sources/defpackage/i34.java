package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i34 implements m34 {
    public final xs9 a;

    public i34(xs9 xs9Var) {
        xs9Var.getClass();
        this.a = xs9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i34) && this.a == ((i34) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetMostWatchedSort(sort=" + this.a + ")";
    }
}
