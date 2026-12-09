package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qmk {
    public static final uoa b = new uoa(14);
    public static final qmk c;
    public final pmk a;

    static {
        List list = Collections.EMPTY_LIST;
        c = new qmk(new pmk());
    }

    public qmk(pmk pmkVar) {
        this.a = pmkVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qmk) && ((qmk) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return ~this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
