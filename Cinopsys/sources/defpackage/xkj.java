package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xkj implements ykj {
    public final List a;

    public xkj(List list) {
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
        return (obj instanceof xkj) && e77.i(this.a, ((xkj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("Rows(rows=", ")", this.a);
    }
}
