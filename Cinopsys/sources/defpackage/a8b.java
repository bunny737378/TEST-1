package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class a8b {
    public static final z7b Companion = new z7b();
    public final y7b a;
    public final int b;
    public final int c;

    public /* synthetic */ a8b(int i, y7b y7bVar, int i2, int i3) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, w7b.a.e());
            throw null;
        }
        this.a = y7bVar;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a8b)) {
            return false;
        }
        a8b a8bVar = (a8b) obj;
        return this.a == a8bVar.a && this.b == a8bVar.b && this.c == a8bVar.c;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaywallAnimation(type=");
        sb.append(this.a);
        sb.append(", msDelay=");
        sb.append(this.b);
        sb.append(", msDuration=");
        return cg5.o(sb, this.c, ')');
    }
}
