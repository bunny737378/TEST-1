package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vy7 implements gz7 {
    public final pz7 a;

    public vy7(pz7 pz7Var) {
        this.a = pz7Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vy7) && this.a.equals(((vy7) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowQuickMenu(item=" + this.a + ")";
    }
}
