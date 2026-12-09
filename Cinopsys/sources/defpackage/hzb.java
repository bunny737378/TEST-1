package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hzb implements z2c {
    public final i1f a;

    public hzb(i1f i1fVar) {
        this.a = i1fVar;
    }

    public final i1f a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hzb) && this.a == ((hzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeAnimeSubTabFromPager(subTab=" + this.a + ")";
    }
}
