package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tzb implements z2c {
    public final rk4 a;

    public tzb(rk4 rk4Var) {
        this.a = rk4Var;
    }

    public final rk4 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof tzb) && this.a == ((tzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeShowDroppedSortOption(option=" + this.a + ")";
    }
}
