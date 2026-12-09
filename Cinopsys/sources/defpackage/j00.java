package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j00 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ j00(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                return Boolean.valueOf(e77.i(obj, obj2));
            case 1:
            default:
                ((Integer) obj).getClass();
                return obj2;
        }
    }
}
