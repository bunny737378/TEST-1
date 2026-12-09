package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wbj implements ybj {
    public final String a;

    public wbj(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wbj) && this.a.equals(((wbj) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Failed(reason=", this.a, ")");
    }
}
