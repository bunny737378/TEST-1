package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class u2j extends la3 {
    public ArrayList v;
    public /* synthetic */ Object w;
    public final /* synthetic */ v2j x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2j(v2j v2jVar, la3 la3Var) {
        super(la3Var);
        this.x = v2jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.A(null, this);
    }
}
