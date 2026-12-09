package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dje implements eje {
    public static final cje Companion = new cje();
    public final sb3 a;

    public /* synthetic */ dje(int i, sb3 sb3Var) {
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
        return (obj instanceof dje) && e77.i(this.a, ((dje) obj).a);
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

    public dje() {
        this.a = null;
    }
}
