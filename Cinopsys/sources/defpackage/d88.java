package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d88 {
    public final boolean a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d88(int i) {
        this.a = i;
    }

    public static final /* synthetic */ d88 a(int i) {
        return new d88(i);
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int c() {
        return this.a ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d88) {
            return this.a == ((d88) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a ? 1 : 0);
    }

    public final String toString() {
        boolean z = this.a;
        if (z) {
            return z ? "Assertive" : "Unknown";
        }
        return "Polite";
    }
}
