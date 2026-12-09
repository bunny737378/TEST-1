package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k2f extends o2f {
    public final l2f a;

    public k2f(l2f l2fVar) {
        l2fVar.getClass();
        this.a = l2fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k2f) && this.a == ((k2f) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failed(reason=" + this.a + ')';
    }
}
