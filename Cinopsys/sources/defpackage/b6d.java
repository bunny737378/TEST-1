package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b6d implements e6d {
    public final int a;
    public final int b;

    public b6d(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b6d)) {
            return false;
        }
        b6d b6dVar = (b6d) obj;
        return this.a == b6dVar.a && this.b == b6dVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "MoveItem(fromIndex=", ", toIndex=", ")");
    }
}
