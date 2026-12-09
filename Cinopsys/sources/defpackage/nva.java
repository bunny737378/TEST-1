package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nva extends la3 {
    public String v;
    public /* synthetic */ Object w;
    public final /* synthetic */ uva x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nva(uva uvaVar, la3 la3Var) {
        super(la3Var);
        this.x = uvaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.d(null, null, this);
    }
}
