package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bp3 extends la3 {
    public boolean v;
    public ojg w;
    public /* synthetic */ Object x;
    public final /* synthetic */ mp3 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp3(mp3 mp3Var, la3 la3Var) {
        super(la3Var);
        this.y = mp3Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.h(false, null, this);
    }
}
