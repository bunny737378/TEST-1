package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w5 implements x5 {
    public final String q;

    public w5(String str) {
        this.q = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof w5) && this.q.equals(((w5) obj).q);
        }
        return true;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return lra.p("Other(label=", this.q, ")");
    }
}
