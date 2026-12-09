package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bjc implements ejc {
    public final String a;

    public bjc(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bjc) && e77.i(this.a, ((bjc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Failed(message=", this.a, ")");
    }
}
