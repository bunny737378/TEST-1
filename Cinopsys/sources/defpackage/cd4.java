package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cd4 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof cd4) {
            return this.a == ((cd4) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "Picker";
        }
        return i == 1 ? "Input" : "Unknown";
    }
}
