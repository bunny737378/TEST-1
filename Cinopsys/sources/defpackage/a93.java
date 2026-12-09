package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a93 implements c93 {
    public final int a;
    public final int b;

    public a93(int i, int i2) {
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
        if (!(obj instanceof a93)) {
            return false;
        }
        a93 a93Var = (a93) obj;
        return this.a == a93Var.a && this.b == a93Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "MoveItem(fromIndex=", ", toIndex=", ")");
    }
}
