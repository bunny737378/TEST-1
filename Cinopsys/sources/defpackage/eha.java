package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eha extends la3 {
    public Integer v;
    public /* synthetic */ Object w;
    public final /* synthetic */ fha x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eha(fha fhaVar, la3 la3Var) {
        super(la3Var);
        this.x = fhaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.c(this, null, null);
    }
}
