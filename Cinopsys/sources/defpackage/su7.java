package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class su7 {
    public static final List b = bn1.O(new su7(1), new su7(2), new su7(4));
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ su7(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof su7) {
            return this.a == ((su7) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        byte b2 = this.a;
        if (b2 == 1) {
            return "CR";
        }
        if (b2 == 2) {
            return "LF";
        }
        if (b2 == 4) {
            return "CRLF";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : b) {
            if ((((su7) obj).a | b2) == b2) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }
}
