package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ny7 implements gz7 {
    public final c18 a;

    public ny7(c18 c18Var) {
        this.a = c18Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ny7) && this.a == ((ny7) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetSortOption(option=" + this.a + ")";
    }
}
