package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uq2 extends vq2 {
    public final String a;

    public uq2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof uq2) && this.a.equals(((uq2) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Text(content=", this.a, ")");
    }
}
