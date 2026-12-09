package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class npa {
    public final String a;

    public npa(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof npa) && this.a.equals(((npa) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("OpaqueKey(key=", this.a, ")");
    }
}
