package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ts2 implements it2 {
    public final euh a;

    public ts2(euh euhVar) {
        this.a = euhVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ts2) && this.a.equals(((ts2) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PickGif(gif=" + this.a + ")";
    }
}
