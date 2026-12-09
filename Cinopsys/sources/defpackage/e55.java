package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e55 implements t55 {
    public final g75 a;

    public e55(g75 g75Var) {
        this.a = g75Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof e55) && this.a == ((e55) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeTypeFilter(filter=" + this.a + ")";
    }
}
