package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bfb implements gfb {
    public final fc5 a;

    public bfb(fc5 fc5Var) {
        this.a = fc5Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof bfb) && this.a == ((bfb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetFilter(filter=" + this.a + ")";
    }
}
