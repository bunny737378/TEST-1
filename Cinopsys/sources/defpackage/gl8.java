package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gl8 implements hl8 {
    public static final fl8 Companion = new fl8();
    public final sb3 a;

    public /* synthetic */ gl8(int i, sb3 sb3Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = sb3Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gl8) && e77.i(this.a, ((gl8) obj).a);
    }

    public final int hashCode() {
        sb3 sb3Var = this.a;
        if (sb3Var == null) {
            return 0;
        }
        return sb3Var.hashCode();
    }

    public final String toString() {
        return "Rectangle(corners=" + this.a + ')';
    }

    public gl8() {
        this.a = null;
    }
}
