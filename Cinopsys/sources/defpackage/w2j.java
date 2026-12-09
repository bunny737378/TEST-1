package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w2j {
    public final int a;
    public final int b;

    public w2j(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2j)) {
            return false;
        }
        w2j w2jVar = (w2j) obj;
        return this.a == w2jVar.a && this.b == w2jVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "WatchProgress(watched=", ", total=", ")");
    }
}
