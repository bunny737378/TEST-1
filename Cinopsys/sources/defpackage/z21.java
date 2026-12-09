package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z21 implements a31 {
    public final String a;

    public z21(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof z21) && this.a.equals(((z21) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Skipped(reason=", this.a, ")");
    }
}
