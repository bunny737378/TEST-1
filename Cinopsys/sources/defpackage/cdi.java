package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cdi extends la3 {
    public final /* synthetic */ kdi A;
    public int B;
    public boolean v;
    public boolean w;
    public boolean x;
    public gz6 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdi(kdi kdiVar, la3 la3Var) {
        super(la3Var);
        this.A = kdiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.d(false, this);
    }
}
