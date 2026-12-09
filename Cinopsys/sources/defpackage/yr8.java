package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yr8 {
    public static final xr8 Companion = new xr8();
    public final int a;

    public yr8(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yr8) && this.a == ((yr8) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "MdblistFlexibleCount(total=", ")");
    }
}
