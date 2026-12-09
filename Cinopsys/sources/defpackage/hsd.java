package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hsd implements isd {
    public final String a;

    public hsd(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hsd) && this.a.equals(((hsd) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UpdateQuery(query=", this.a, ")");
    }
}
