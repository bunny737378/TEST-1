package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class esa {
    public final List a;
    public final String b;

    public esa(List list, String str) {
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof esa)) {
            return false;
        }
        esa esaVar = (esa) obj;
        return this.a.equals(esaVar.a) && e77.i(this.b, esaVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "OtherFavouritesPage(items=" + this.a + ", nextCursor=" + this.b + ")";
    }
}
