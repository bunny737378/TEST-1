package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vl5 implements wl5 {
    public final sl5 a;

    public vl5(sl5 sl5Var) {
        this.a = sl5Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vl5) && this.a.equals(((vl5) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(paginator=" + this.a + ")";
    }
}
