package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class skb {
    public final int a;
    public final int b;

    public skb(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof skb)) {
            return false;
        }
        skb skbVar = (skb) obj;
        return this.a == skbVar.a && this.b == skbVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "PlayTally(plays=", ", rewatches=", ")");
    }
}
