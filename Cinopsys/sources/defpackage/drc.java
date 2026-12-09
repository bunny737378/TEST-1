package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class drc implements jrc {
    public final lrc a;

    public drc(lrc lrcVar) {
        lrcVar.getClass();
        this.a = lrcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof drc) && this.a == ((drc) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LoadMore(filter=" + this.a + ")";
    }
}
