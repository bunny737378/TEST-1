package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ko5 {
    public final List a;

    public ko5(List list) {
        this.a = list;
        lo5.a(list);
        if (list.size() <= 0) {
            return;
        }
        lra.z(list.get(0));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ko5) {
            return this.a.equals(((ko5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("Settings(settings=", ")", this.a);
    }
}
