package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pvf implements qvf {
    public final String a;

    public pvf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof pvf) && this.a.equals(((pvf) obj).a);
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
