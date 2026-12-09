package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gsd implements isd {
    public final String a;

    public gsd(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof gsd) && this.a.equals(((gsd) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("SelectRecentSearch(query=", this.a, ")");
    }
}
