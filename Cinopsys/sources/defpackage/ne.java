package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ne {
    public final String a;

    public ne(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ne) {
            return e77.i(this.a, ((ne) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
