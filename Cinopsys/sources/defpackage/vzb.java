package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vzb implements z2c {
    public final i1f a;

    public vzb(i1f i1fVar) {
        this.a = i1fVar;
    }

    public final i1f a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vzb) && this.a == ((vzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeShowSubTabFromPager(subTab=" + this.a + ")";
    }
}
