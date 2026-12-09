package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rli implements Comparable {
    public final short q;

    public /* synthetic */ rli(short s) {
        this.q = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return e77.s(this.q & 65535, ((rli) obj).q & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rli) {
            return this.q == ((rli) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.q);
    }

    public final String toString() {
        return String.valueOf(this.q & 65535);
    }
}
