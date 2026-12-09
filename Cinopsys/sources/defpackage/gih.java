package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gih {
    public final List a;
    public final List b;

    public gih(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gih)) {
            return false;
        }
        gih gihVar = (gih) obj;
        return this.a.equals(gihVar.a) && this.b.equals(gihVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Gallery(posters=" + this.a + ", backdrops=" + this.b + ")";
    }
}
