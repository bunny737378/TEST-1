package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kyb extends ojg implements ut5 {
    public final /* synthetic */ lqd A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ hc3 C;
    public final /* synthetic */ byte w;
    public final /* synthetic */ mzf x;
    public final /* synthetic */ int y;
    public final /* synthetic */ w04 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kyb(mzf mzfVar, int i, w04 w04Var, lqd lqdVar, boolean z, hc3 hc3Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = mzfVar;
        this.y = i;
        this.z = w04Var;
        this.A = lqdVar;
        this.B = z;
        this.C = hc3Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((kyb) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((kyb) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new kyb(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
            default:
                return new kyb(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = this.C;
        boolean z = this.B;
        int i = this.y;
        mzf mzfVar = this.x;
        lqd lqdVar = this.A;
        w04 w04Var = this.z;
        switch (b) {
            case 0:
                d26.N(obj);
                k3b k3bVar = (k3b) mzfVar.get(new Integer(i));
                if (k3bVar != null) {
                    int iY0 = (int) w04Var.y0(((cf4) k3bVar.q).q);
                    int iY1 = (int) w04Var.y0(((cf4) k3bVar.t).q);
                    int iH = lqdVar.f.h();
                    int iH2 = (iY1 / 2) + (iY0 - (lqdVar.b.h() / 2));
                    if (z) {
                        iH2 = iH - iH2;
                    }
                    i53.A(hc3Var, null, null, new jyb(lqdVar, zsk.u(iH2, 0, iH), null, (byte) 0), 3);
                }
                break;
            default:
                d26.N(obj);
                k3b k3bVar2 = (k3b) mzfVar.get(new Integer(i));
                if (k3bVar2 != null) {
                    int iY2 = (int) w04Var.y0(((cf4) k3bVar2.q).q);
                    int iY3 = (int) w04Var.y0(((cf4) k3bVar2.t).q);
                    int iH3 = lqdVar.f.h();
                    int iH4 = (iY3 / 2) + (iY2 - (lqdVar.b.h() / 2));
                    if (z) {
                        iH4 = iH3 - iH4;
                    }
                    i53.A(hc3Var, null, null, new jyb(lqdVar, zsk.u(iH4, 0, iH3), null, (byte) 1), 3);
                }
                break;
        }
        return woiVar;
    }
}
