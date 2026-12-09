package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wzb implements z2c {
    public final uxf a;

    public wzb(uxf uxfVar) {
        this.a = uxfVar;
    }

    public final uxf a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wzb) && this.a == ((wzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeSmartListsSortOption(option=" + this.a + ")";
    }
}
