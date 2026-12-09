package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nvf implements qvf {
    public final wwf a;

    public nvf(wwf wwfVar) {
        this.a = wwfVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof nvf) && this.a == ((nvf) obj).a;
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
