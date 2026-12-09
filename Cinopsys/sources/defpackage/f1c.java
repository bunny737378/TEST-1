package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f1c implements z2c {
    public final l1f a;

    public f1c(l1f l1fVar) {
        this.a = l1fVar;
    }

    public final l1f a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof f1c) && this.a.equals(((f1c) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OpenEpisodeSheet(item=" + this.a + ")";
    }
}
