package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ei3 {
    public final String a;
    public final et5 b;

    public ei3(String str, et5 et5Var) {
        this.a = str;
        this.b = et5Var;
    }

    public final et5 a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei3)) {
            return false;
        }
        ei3 ei3Var = (ei3) obj;
        return e77.i(this.a, ei3Var.a) && this.b == ei3Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomAccessibilityAction(label=" + this.a + ", action=" + this.b + ")";
    }
}
