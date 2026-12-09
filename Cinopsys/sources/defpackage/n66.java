package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class n66 {
    public final IOException a;

    public n66(IOException iOException) {
        this.a = iOException;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof n66) && this.a.equals(((n66) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failed(exception=" + this.a + ')';
    }
}
