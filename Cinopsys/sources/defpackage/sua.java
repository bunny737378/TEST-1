package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sua extends uua {
    public final b1d a;

    public sua(b1d b1dVar) {
        this.a = b1dVar;
    }

    @Override // defpackage.uua
    public final b1d a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sua) {
            return this.a.equals(((sua) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
