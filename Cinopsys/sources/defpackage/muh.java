package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class muh extends la3 {
    public String v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ wuh y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public muh(wuh wuhVar, la3 la3Var) {
        super(la3Var);
        this.y = wuhVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.h(0, this, null);
    }
}
