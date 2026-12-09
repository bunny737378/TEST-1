package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ht2 implements it2 {
    public final boolean a;

    public ht2(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ht2) && this.a == ((ht2) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("UpdateSpoilerFlag(isSpoiler=", ")", this.a);
    }
}
