package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yii extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ dji B;
    public int C;
    public zmb v;
    public String w;
    public String[] x;
    public int y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yii(dji djiVar, la3 la3Var) {
        super(la3Var);
        this.B = djiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.e(null, 0, this);
    }
}
