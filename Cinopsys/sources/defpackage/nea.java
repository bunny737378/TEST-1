package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nea extends la3 {
    public boolean A;
    public /* synthetic */ Object B;
    public final /* synthetic */ kfa C;
    public int D;
    public String v;
    public cea w;
    public int x;
    public int y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nea(kfa kfaVar, la3 la3Var) {
        super(la3Var);
        this.C = kfaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(null, 0, 0, false, false, this);
    }
}
