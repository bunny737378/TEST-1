package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rmb {
    public final int a;

    public /* synthetic */ rmb(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rmb) {
            return this.a == ((rmb) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "PointerKeyboardModifiers(packedValue=", ")");
    }
}
