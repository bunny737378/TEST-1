package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s5i extends u5i {
    public final String a;

    public s5i(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof s5i) && this.a.equals(((s5i) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Failure(message=", this.a, ")");
    }
}
