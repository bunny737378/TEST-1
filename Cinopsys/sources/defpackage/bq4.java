package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bq4 {
    public final String a;

    public bq4(String str) {
        if (str != null) {
            this.a = str;
        } else {
            vbd.s("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bq4)) {
            return false;
        }
        return this.a.equals(((bq4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return tb2.q(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
