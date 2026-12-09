package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pde implements pfe {
    public final i4 a;

    public pde(i4 i4Var) {
        this.a = i4Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof pde) && this.a == ((pde) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetAccentTheme(theme=" + this.a + ")";
    }
}
