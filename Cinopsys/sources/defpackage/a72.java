package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a72 extends c72 {
    public final Exception a;

    public a72(Exception exc) {
        this.a = exc;
    }

    public final Throwable a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof a72) && this.a.equals(((a72) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Error(throwable=" + this.a + ")";
    }
}
