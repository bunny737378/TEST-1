package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class om0 {
    public final int a;

    public /* synthetic */ om0(int i) {
        this.a = i;
    }

    public static final /* synthetic */ om0 a(int i) {
        return new om0(i);
    }

    public final /* synthetic */ int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof om0) {
            return this.a == ((om0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "AutoClearFocusBehavior(value=", ")");
    }
}
