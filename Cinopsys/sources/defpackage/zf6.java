package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zf6 implements bh6 {
    public final int a;

    public zf6(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zf6) && this.a == ((zf6) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "ChangeTab(tabIndex=", ")");
    }
}
