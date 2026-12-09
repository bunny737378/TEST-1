package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ahc extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ akd w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahc(akd akdVar, la3 la3Var) {
        super(la3Var);
        this.w = akdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.p(null, null, this);
    }
}
