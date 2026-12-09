package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class izb implements z2c {
    public final s4c a;

    public izb(s4c s4cVar) {
        this.a = s4cVar;
    }

    public final s4c a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof izb) && this.a == ((izb) obj).a;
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
