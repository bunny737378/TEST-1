package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dsd implements isd {
    public final String a;

    public dsd(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof dsd) && this.a.equals(((dsd) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("RemoveRecentSearch(query=", this.a, ")");
    }
}
