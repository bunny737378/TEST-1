package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n0c implements z2c {
    public final String a;

    public n0c(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof n0c) && this.a.equals(((n0c) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("DeleteList(localId=", this.a, ")");
    }
}
