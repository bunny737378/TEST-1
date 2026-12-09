package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bt2 implements it2 {
    public final yth a;

    public bt2(yth ythVar) {
        this.a = ythVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof bt2) && this.a.equals(((bt2) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "StartReply(parentComment=" + this.a + ")";
    }
}
