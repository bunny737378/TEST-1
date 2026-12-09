package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r2c implements z2c {
    public final String a;

    public r2c(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof r2c) && this.a.equals(((r2c) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UnlikeList(listBackendId=", this.a, ")");
    }
}
