package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class grc implements jrc {
    public final src a;

    public grc(src srcVar) {
        srcVar.getClass();
        this.a = srcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof grc) && e77.i(this.a, ((grc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowRateSheet(item=" + this.a + ")";
    }
}
