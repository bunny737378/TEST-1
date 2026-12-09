package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ydd extends bed {
    public final Exception a;

    public ydd(Exception exc) {
        this.a = exc;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ydd) && this.a.equals(((ydd) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Error(exception=" + this.a + ")";
    }
}
