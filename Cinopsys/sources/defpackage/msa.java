package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class msa implements qsa {
    public final ce6 a;

    public msa(ce6 ce6Var) {
        this.a = ce6Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof msa) && this.a == ((msa) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RetrySection(section=" + this.a + ")";
    }
}
