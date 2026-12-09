package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jfe implements pfe {
    public final q6h a;

    public jfe(q6h q6hVar) {
        this.a = q6hVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof jfe) && this.a == ((jfe) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetThemeMode(mode=" + this.a + ")";
    }
}
