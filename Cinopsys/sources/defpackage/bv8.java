package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bv8 {
    public static final av8 Companion = new av8();
    public final List a;
    public final String b;

    public bv8(List list, String str) {
        list.getClass();
        this.a = list;
        this.b = str;
    }

    public final List a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bv8)) {
            return false;
        }
        bv8 bv8Var = (bv8) obj;
        return e77.i(this.a, bv8Var.a) && e77.i(this.b, bv8Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "MdblistListItemsPage(items=" + this.a + ", nextCursor=" + this.b + ")";
    }
}
