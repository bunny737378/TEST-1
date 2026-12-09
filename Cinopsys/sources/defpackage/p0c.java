package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p0c implements z2c {
    public final String a;

    public p0c(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof p0c) && this.a.equals(((p0c) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("DeleteSmartList(localId=", this.a, ")");
    }
}
