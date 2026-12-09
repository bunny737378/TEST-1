package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rm8 implements sm8 {
    public final int a;

    public rm8(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rm8) && this.a == ((rm8) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "Success(items=", ")");
    }
}
