package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l7d implements n7d {
    public final kcc a;

    public l7d(kcc kccVar) {
        this.a = kccVar;
    }

    public final kcc a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof l7d) && this.a == ((l7d) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SelectScope(scope=" + this.a + ")";
    }
}
