package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oma extends qma {
    public final String a;

    public oma(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof oma) && this.a.equals(((oma) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Error(message=", this.a, ")");
    }
}
