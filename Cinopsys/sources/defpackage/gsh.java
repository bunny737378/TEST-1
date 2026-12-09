package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gsh extends ish {
    public final String a;
    public final int b;

    public gsh(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gsh)) {
            return false;
        }
        gsh gshVar = (gsh) obj;
        return e77.i(this.a, gshVar.a) && this.b == gshVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Integer.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return tb2.n("Watched(watchedAt=", this.a, ", plays=", this.b, ")");
    }
}
