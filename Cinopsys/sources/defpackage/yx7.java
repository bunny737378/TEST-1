package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yx7 implements gz7 {
    public final int a;
    public final int b;

    public yx7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yx7)) {
            return false;
        }
        yx7 yx7Var = (yx7) obj;
        return this.a == yx7Var.a && this.b == yx7Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "MoveItem(fromIndex=", ", toIndex=", ")");
    }
}
