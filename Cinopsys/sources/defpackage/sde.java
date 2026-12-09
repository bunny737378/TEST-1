package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sde implements pfe {
    public final kb0 a;

    public sde(kb0 kb0Var) {
        this.a = kb0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof sde) && this.a == ((sde) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetAppLanguage(language=" + this.a + ")";
    }
}
