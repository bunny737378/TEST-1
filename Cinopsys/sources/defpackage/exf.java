package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class exf implements kxf {
    public final wwf a;

    public exf(wwf wwfVar) {
        this.a = wwfVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof exf) && this.a == ((exf) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Media(type=" + this.a + ")";
    }
}
