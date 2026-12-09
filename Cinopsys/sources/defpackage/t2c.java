package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t2c implements z2c {
    public final String a;

    public t2c(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof t2c) && this.a.equals(((t2c) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UpdateLikedListsSearchQuery(query=", this.a, ")");
    }
}
