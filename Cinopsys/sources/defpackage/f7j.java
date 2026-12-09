package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f7j implements g7j {
    public final b7j a;

    public f7j(b7j b7jVar) {
        this.a = b7jVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof f7j) && this.a.equals(((f7j) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Watching(response=" + this.a + ")";
    }
}
