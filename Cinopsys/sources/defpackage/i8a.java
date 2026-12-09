package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i8a extends la3 {
    public List v;
    public /* synthetic */ Object w;
    public final /* synthetic */ l8a x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8a(l8a l8aVar, la3 la3Var) {
        super(la3Var);
        this.x = l8aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.p(null, this);
    }
}
