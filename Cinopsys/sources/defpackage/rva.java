package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rva extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ uva w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rva(uva uvaVar, la3 la3Var) {
        super(la3Var);
        this.w = uvaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.h(this, null, null);
    }
}
