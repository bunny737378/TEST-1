package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lw8 {
    public static final kw8 Companion = new kw8();
    public final List a;

    public lw8(List list) {
        list.getClass();
        this.a = list;
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lw8) && e77.i(this.a, ((lw8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("MdblistListsPage(lists=", ")", this.a);
    }
}
