package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lug extends la3 {
    public cug v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ pug y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lug(pug pugVar, la3 la3Var) {
        super(la3Var);
        this.y = pugVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(null, 0, null, this);
    }
}
