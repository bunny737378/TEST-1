package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g8d extends qf7 implements gt5 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g8d(Object obj, Object obj2, byte b) {
        super(1);
        this.t = b;
        this.u = obj;
        this.v = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean z;
        byte b = this.t;
        Object obj2 = this.u;
        Object obj3 = this.v;
        switch (b) {
            case 0:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                ((e4a) obj2).setValue(new rma(dh7Var.Y(0L)));
                ((e4a) obj3).setValue(new a57(dh7Var.a()));
                return woi.a;
            default:
                bk7 bk7Var = (bk7) obj;
                bk7 bk7Var2 = (bk7) obj3;
                bk7Var.getClass();
                z8d z8dVar = (z8d) obj2;
                if (z8dVar.r.contains(bk7Var.getKey())) {
                    int iOrdinal = z8dVar.g.ordinal();
                    z = true;
                    if (iOrdinal == 0) {
                        int iOrdinal2 = z8dVar.d().ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                qp3.c();
                                return null;
                            }
                            if (((int) (bk7Var.c() & 4294967295L)) != ((int) (bk7Var2.c() & 4294967295L))) {
                                z = false;
                            }
                        } else if (((int) (bk7Var.c() >> 32)) != ((int) (bk7Var2.c() >> 32))) {
                            z = false;
                        }
                    } else if (iOrdinal != 1) {
                        qp3.c();
                        return null;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
