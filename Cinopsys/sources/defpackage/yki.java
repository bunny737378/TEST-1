package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yki implements Comparable {
    public final byte q;

    public /* synthetic */ yki(byte b) {
        this.q = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return e77.s(this.q & 255, ((yki) obj).q & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yki) {
            return this.q == ((yki) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.q);
    }

    public final String toString() {
        return String.valueOf(this.q & 255);
    }
}
