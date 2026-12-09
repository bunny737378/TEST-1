package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h84 implements w84 {
    public final s4c a;

    public h84(s4c s4cVar) {
        this.a = s4cVar;
    }

    public final s4c a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof h84) && this.a == ((h84) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeLayoutStyle(style=" + this.a + ")";
    }
}
