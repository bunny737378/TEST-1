package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class m8d extends qf7 implements gt5 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m8d(Object obj, byte b) {
        super(1);
        this.t = b;
        this.u = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.t;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                ((e4a) obj2).setValue(new rma(dh7Var.Y(0L)));
                return woi.a;
            default:
                bk7 bk7Var = (bk7) obj;
                bk7Var.getClass();
                return Boolean.valueOf(bk7Var.getIndex() != ((bk7) obj2).getIndex());
        }
    }
}
