package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class aek extends la3 {
    public String v;
    public /* synthetic */ Object w;
    public final /* synthetic */ dek x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aek(dek dekVar, la3 la3Var) {
        super(la3Var);
        this.x = dekVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.a(null, null, this);
    }
}
