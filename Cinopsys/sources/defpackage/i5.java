package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i5 implements jd4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.jd4
    public final void a() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((et5) obj3).b();
                ((ns7) obj2).h().f((h5) obj);
                break;
            default:
                ((kzf) obj3).remove(obj2);
                ((t00) obj).d.k(obj2);
                break;
        }
    }
}
