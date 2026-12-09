package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pah {
    public final boolean a;

    public final boolean equals(Object obj) {
        if (obj instanceof pah) {
            return this.a == ((pah) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a ? 1 : 0);
    }

    public final String toString() {
        boolean z = this.a;
        if (z) {
            return z ? "Minute" : "";
        }
        return "Hour";
    }
}
