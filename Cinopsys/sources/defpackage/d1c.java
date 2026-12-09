package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d1c implements z2c {
    public final l1f a;
    public final boolean b;

    public d1c(l1f l1fVar) {
        this.a = l1fVar;
        this.b = false;
    }

    public final l1f a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1c)) {
            return false;
        }
        d1c d1cVar = (d1c) obj;
        return e77.i(this.a, d1cVar.a) && this.b == d1cVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MarkNextEpisodeWatched(item=" + this.a + ", pickDate=" + this.b + ")";
    }

    public d1c(l1f l1fVar, boolean z) {
        this.a = l1fVar;
        this.b = z;
    }
}
