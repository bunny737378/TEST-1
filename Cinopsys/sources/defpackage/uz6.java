package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uz6 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof uz6) {
            return this.a == ((uz6) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "IndirectPointerEventPrimaryDirectionalMotionAxis(value=", ")");
    }
}
