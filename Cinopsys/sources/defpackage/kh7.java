package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kh7 {
    public final int a;

    public kh7(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kh7) && this.a == ((kh7) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return cg5.o(new StringBuilder("LayoutInfo(layoutId="), this.a, ')');
    }
}
