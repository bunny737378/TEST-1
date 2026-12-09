package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hsh extends ish {
    public final String a;
    public final int b;

    public hsh(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hsh)) {
            return false;
        }
        hsh hshVar = (hsh) obj;
        return e77.i(this.a, hshVar.a) && this.b == hshVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Integer.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return tb2.n("Watching(watchedAt=", this.a, ", plays=", this.b, ")");
    }
}
