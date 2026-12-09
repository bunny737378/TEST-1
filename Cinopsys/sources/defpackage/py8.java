package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class py8 {
    public static final oy8 Companion = new oy8();
    public static final zj7[] b = {e77.H(ip7.t, new cl8(20))};
    public final List a;

    public /* synthetic */ py8(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            n7b.c0(i, 1, ny8.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof py8) && e77.i(this.a, ((py8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("MdblistPlayRemoveRequest(playIds=", ")", this.a);
    }

    public py8(List list) {
        list.getClass();
        this.a = list;
    }
}
