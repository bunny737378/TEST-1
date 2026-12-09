package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ocj implements pcj {
    public final String a;

    public ocj(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ocj) && this.a.equals(((ocj) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Threw(message=", this.a, ")");
    }
}
