package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d55 implements t55 {
    public final e75 a;

    public d55(e75 e75Var) {
        this.a = e75Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof d55) && this.a == ((d55) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeSortOption(option=" + this.a + ")";
    }
}
