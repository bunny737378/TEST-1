package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hxf implements kxf {
    public final String a;

    public hxf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hxf) && this.a.equals(((hxf) obj).a);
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
