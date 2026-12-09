package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o8h extends la3 {
    public ixa v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ s8h y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8h(s8h s8hVar, la3 la3Var) {
        super(la3Var);
        this.y = s8hVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.b(null, false, null, this);
    }
}
