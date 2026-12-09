package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c34 implements m34 {
    public final int a;

    public c34(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c34) && this.a == ((c34) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ExpandStudio(companyId=", ")");
    }
}
