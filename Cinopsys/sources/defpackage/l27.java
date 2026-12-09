package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l27 {
    public final byte a;

    public final boolean equals(Object obj) {
        if (obj instanceof l27) {
            return this.a == ((l27) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        byte b = this.a;
        if (b == 1) {
            return "Touch";
        }
        return b == 2 ? "Keyboard" : "Error";
    }
}
