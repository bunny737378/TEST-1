package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class or0 {
    public final List a;

    public or0(List list) {
        if (list != null) {
            this.a = list;
        } else {
            vbd.s("Null entries");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof or0) {
            return this.a.equals(((or0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return ee6.i("}", new StringBuilder("Tracestate{entries="), this.a);
    }
}
