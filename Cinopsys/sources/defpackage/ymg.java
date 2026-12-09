package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ymg extends bng {
    public final ujc a;

    public ymg(ujc ujcVar) {
        this.a = ujcVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ymg) && this.a.equals(((ymg) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Error(error=" + this.a + ')';
    }
}
