package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sf6 implements bh6 {
    public final rc5 a;

    public sf6(rc5 rc5Var) {
        this.a = rc5Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof sf6) && this.a.equals(((sf6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeShowAdvancedFilters(filters=" + this.a + ")";
    }
}
