package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b35 {
    public static final b35 c = new b35(0, false);
    public static final b35 d = new b35(0, true);
    public final int a;
    public final boolean b;

    public b35(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b35)) {
            return false;
        }
        b35 b35Var = (b35) obj;
        return this.a == b35Var.a && this.b == b35Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FaceAngle(yaw=" + this.a + ", back=" + this.b + ")";
    }
}
