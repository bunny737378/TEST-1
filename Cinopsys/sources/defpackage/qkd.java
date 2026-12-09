package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qkd implements rkd {
    public final String a;

    public qkd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof qkd) && this.a.equals(((qkd) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Runtime(range=", this.a, ")");
    }
}
