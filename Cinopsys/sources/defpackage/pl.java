package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pl {
    public final String a;

    public pl(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof pl) && this.a.equals(((pl) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("AiredOnDate(formatted=", this.a, ")");
    }
}
