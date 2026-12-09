package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k55 implements t55 {
    public final int a;
    public final int b;

    public k55(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k55)) {
            return false;
        }
        k55 k55Var = (k55) obj;
        return this.a == k55Var.a && this.b == k55Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "MoveItem(fromIndex=", ", toIndex=", ")");
    }
}
