package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class v4b {
    public final List a;
    public final List b;

    public v4b(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ql2.R0(this.a, ", ", null, null, null, 62));
        sb.append('(');
        return tb2.p(sb, ql2.R0(this.b, ";", null, null, null, 62), ')');
    }
}
