package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wj4 implements zj4 {
    public final String a;

    public wj4(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wj4) && this.a.equals(((wj4) obj).a);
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
