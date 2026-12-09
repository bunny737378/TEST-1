package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rde implements pfe {
    public final v30 a;

    public rde(v30 v30Var) {
        this.a = v30Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof rde) && this.a == ((rde) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetAnimeTitleLanguage(language=" + this.a + ")";
    }
}
