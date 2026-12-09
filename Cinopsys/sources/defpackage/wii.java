package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wii extends la3 {
    public byte A;
    public /* synthetic */ Object B;
    public final /* synthetic */ dji C;
    public int D;
    public zmb v;
    public String w;
    public String[] x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wii(dji djiVar, la3 la3Var) {
        super(la3Var);
        this.C = djiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(null, 0, this);
    }
}
