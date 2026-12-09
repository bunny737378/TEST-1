package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cu {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cu(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cu) {
            return this.a == ((cu) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "AndroidContentDataType(androidAutofillType=", ")");
    }
}
