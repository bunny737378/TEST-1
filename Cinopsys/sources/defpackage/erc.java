package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class erc implements jrc {
    public final src a;

    public erc(src srcVar) {
        srcVar.getClass();
        this.a = srcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof erc) && e77.i(this.a, ((erc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RemoveRating(item=" + this.a + ")";
    }
}
