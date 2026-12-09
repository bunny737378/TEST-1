package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ip2 extends ry1 {
    public final yth i;

    public ip2(yth ythVar) {
        this.i = ythVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ip2) && this.i.equals(((ip2) obj).i);
        }
        return true;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return "Reply(parentComment=" + this.i + ")";
    }
}
