package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public final i a;

    public h(i iVar) {
        this.a = iVar;
    }

    public final i a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof h) && this.a.equals(((h) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RetryNextSource(next=" + this.a + ')';
    }
}
