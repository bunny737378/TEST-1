package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ywg {
    public final List a;

    public ywg(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ywg) && this.a.equals(((ywg) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("TableRow(cells=", ")", this.a);
    }
}
