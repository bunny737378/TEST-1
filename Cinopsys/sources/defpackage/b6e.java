package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b6e implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c4b t;

    public /* synthetic */ b6e(c4b c4bVar, byte b) {
        this.q = b;
        this.t = c4bVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        c4b c4bVar = this.t;
        switch (b) {
            case 0:
                s57 s57Var = (s57) obj;
                if ((s57Var instanceof oqb) || (s57Var instanceof mj5)) {
                    c4bVar.i(c4bVar.h() + 1);
                } else if ((s57Var instanceof pqb) || (s57Var instanceof nj5) || (s57Var instanceof nqb)) {
                    c4bVar.i(c4bVar.h() - 1);
                }
                break;
            default:
                Integer num = (Integer) obj;
                if (num != null) {
                    int iIntValue = num.intValue();
                    zk4 zk4Var = jpi.a;
                    c4bVar.i(iIntValue);
                }
                break;
        }
        return woiVar;
    }
}
