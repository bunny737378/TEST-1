package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ew4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ b4b t;

    public /* synthetic */ ew4(b4b b4bVar, byte b) {
        this.q = b;
        this.t = b4bVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        b4b b4bVar = this.t;
        switch (b) {
            case 0:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                b4bVar.i(Float.intBitsToFloat((int) (dh7Var.Y(0L) & 4294967295L)));
                break;
            case 1:
                dh7 dh7Var2 = (dh7) obj;
                dh7Var2.getClass();
                b4bVar.i(Float.intBitsToFloat((int) (dh7Var2.Y(0L) & 4294967295L)));
                break;
            case 2:
                dh7 dh7Var3 = (dh7) obj;
                dh7Var3.getClass();
                b4bVar.i((int) (dh7Var3.a() & 4294967295L));
                break;
            case 3:
                dh7 dh7Var4 = (dh7) obj;
                dh7Var4.getClass();
                b4bVar.i((int) (dh7Var4.a() & 4294967295L));
                break;
            case 4:
                b4bVar.i(((Float) obj).floatValue());
                break;
            case 5:
                u4h u4hVar = (u4h) obj;
                u4hVar.getClass();
                if (u4hVar.f() && b4bVar.h() > 0.7f) {
                    b4bVar.i(b4bVar.h() - 0.05f);
                }
                break;
            default:
                b4bVar.i(((Float) obj).floatValue());
                break;
        }
        return woiVar;
    }
}
