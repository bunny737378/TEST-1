package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lc {
    public final String a;

    public lc(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof lc) && this.a.equals(((lc) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Write(text=", this.a, ")");
    }
}
