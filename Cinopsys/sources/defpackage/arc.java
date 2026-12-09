package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class arc implements jrc {
    public final lrc a;

    public arc(lrc lrcVar) {
        this.a = lrcVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof arc) && this.a == ((arc) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeFilter(filter=" + this.a + ")";
    }
}
