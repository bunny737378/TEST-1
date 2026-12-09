package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ynj implements aoj {
    public final List a;

    public ynj(List list) {
        this.a = list;
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ynj) && this.a.equals(((ynj) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("Lists(lists=", ")", this.a);
    }
}
