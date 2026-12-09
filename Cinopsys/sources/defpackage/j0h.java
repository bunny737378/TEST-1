package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j0h {
    public static final j0h b = new j0h(0);
    public static final j0h c = new j0h(1);
    public static final j0h d = new j0h(2);
    public final int a;

    public j0h(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0h) {
            return this.a == ((j0h) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i & 2) != 0) {
            arrayList.add("LineThrough");
        }
        return arrayList.size() == 1 ? bjb.o("TextDecoration.", arrayList.get(0)) : lra.p("TextDecoration[", a78.a(arrayList, ", ", null, 62), "]");
    }
}
