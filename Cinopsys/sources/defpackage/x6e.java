package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x6e {
    public final xad a;
    public final int b;

    public x6e(int i, xad xadVar) {
        this.a = xadVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x6e)) {
            return false;
        }
        x6e x6eVar = (x6e) obj;
        return this.a == x6eVar.a && this.b == x6eVar.b;
    }

    public final int hashCode() {
        return ((Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31) + 1;
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.a + ", offset=" + this.b + ", selectableId=1)";
    }
}
