package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gp2 extends ry1 {
    public final yth i;

    public gp2(yth ythVar) {
        this.i = ythVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof gp2) && this.i.equals(((gp2) obj).i);
        }
        return true;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return "Edit(comment=" + this.i + ")";
    }
}
