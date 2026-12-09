package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zk4 extends egc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zk4(et5 et5Var, byte b) {
        super(et5Var);
        this.b = b;
    }

    @Override // defpackage.egc
    public final ggc a(Object obj) {
        switch (this.b) {
            case 0:
                return new ggc(this, obj, obj == null, ya6.L, null, true);
            default:
                return new ggc(this, obj, obj == null, null, null, false);
        }
    }
}
