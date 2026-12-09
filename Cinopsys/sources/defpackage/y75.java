package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class y75 extends b85 {
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y75(List list, boolean z) {
        super(list);
        list.getClass();
        this.b = z;
    }

    public final String toString() {
        return "Corner: cubics=" + ql2.R0(this.a, ", ", null, null, new fw4((byte) 11), 30) + " convex=" + this.b;
    }
}
