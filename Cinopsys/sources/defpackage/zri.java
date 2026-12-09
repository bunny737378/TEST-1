package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zri extends dsi {
    public final Exception a;

    public zri(Exception exc) {
        this.a = exc;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zri) && this.a.equals(((zri) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failed(error=" + this.a + ")";
    }
}
