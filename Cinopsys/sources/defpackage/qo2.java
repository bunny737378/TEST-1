package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class qo2 implements o16 {
    public final ArrayList q;

    public qo2(ArrayList arrayList) {
        this.q = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qo2) {
            return this.q.equals(((qo2) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
