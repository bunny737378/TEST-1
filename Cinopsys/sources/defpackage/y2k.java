package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y2k extends la3 {
    public mr2 v;
    public /* synthetic */ Object w;
    public final /* synthetic */ z2k x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2k(z2k z2kVar, la3 la3Var) {
        super(la3Var);
        this.x = z2kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.c(null, this);
    }
}
