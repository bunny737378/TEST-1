package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bre {
    public final int a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ bre(int i, int i2, boolean z) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? true : z, false);
    }

    public static bre a(bre breVar, boolean z, boolean z2, int i) {
        int i2 = breVar.a;
        if ((i & 2) != 0) {
            z = breVar.b;
        }
        return new bre(i2, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bre)) {
            return false;
        }
        bre breVar = (bre) obj;
        return this.a == breVar.a && this.b == breVar.b && this.c == breVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShelfPaging(page=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", isLoading=");
        return lra.r(sb, this.c, ")");
    }

    public bre(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }
}
