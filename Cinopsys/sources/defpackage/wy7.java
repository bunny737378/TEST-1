package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wy7 implements gz7 {
    public final pz7 a;

    public wy7(pz7 pz7Var) {
        this.a = pz7Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wy7) && this.a.equals(((wy7) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowRemoveConfirmation(item=" + this.a + ")";
    }
}
