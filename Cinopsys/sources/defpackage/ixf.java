package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ixf implements kxf {
    public final String a;

    public ixf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ixf) && this.a.equals(((ixf) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Source(name=", this.a, ")");
    }
}
