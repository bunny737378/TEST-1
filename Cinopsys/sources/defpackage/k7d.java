package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k7d implements n7d {
    public final kcc a;

    public k7d(kcc kccVar) {
        kccVar.getClass();
        this.a = kccVar;
    }

    public final kcc a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k7d) && this.a == ((k7d) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Reset(scope=" + this.a + ")";
    }
}
