package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class az7 implements gz7 {
    public final pz7 a;

    public az7(pz7 pz7Var) {
        this.a = pz7Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof az7) && this.a.equals(((az7) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ToggleItemSelected(item=" + this.a + ")";
    }
}
