package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v2c implements z2c {
    public final String a;

    public v2c(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof v2c) && this.a.equals(((v2c) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UpdateMovieDroppedSearchQuery(query=", this.a, ")");
    }
}
