package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tw6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ rw6 v;

    public /* synthetic */ tw6(rw6 rw6Var, int i, int i2) {
        this.q = (byte) 0;
        this.v = rw6Var;
        this.t = i;
        this.u = i2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        rw6 rw6Var = this.v;
        int i = this.u;
        int i2 = this.t;
        q0h q0hVar = (q0h) obj;
        switch (b) {
            case 0:
                long jC = rw6Var.c(ual.c(0, q0hVar.u.length()));
                int iG = h5h.g(jC);
                int iF = h5h.f(jC);
                if (i2 < iG) {
                    i2 = iG;
                }
                if (i2 <= iF) {
                    iF = i2;
                }
                int iG2 = h5h.g(jC);
                int iF2 = h5h.f(jC);
                if (i < iG2) {
                    i = iG2;
                }
                if (i <= iF2) {
                    iF2 = i;
                }
                q0hVar.g(rw6Var.b(ual.c(iF, iF2)));
                break;
            case 1:
                if (i2 < 0 || i < 0) {
                    m17.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i2 + " and " + i + " respectively.");
                }
                long jC2 = rw6Var.c(q0hVar.y);
                int iF3 = h5h.f(jC2);
                int iA = iF3 + i;
                if (((iF3 ^ iA) & (i ^ iA)) < 0) {
                    iA = rw6Var.a();
                }
                long jB = rw6Var.b(ual.c(h5h.f(jC2), Math.min(iA, rw6Var.a())));
                dq4.s(q0hVar, h5h.g(jB), h5h.f(jB));
                int iG3 = h5h.g(jC2);
                int i3 = iG3 - i2;
                if (((i2 ^ iG3) & (iG3 ^ i3)) < 0) {
                    i3 = 0;
                }
                long jB2 = rw6Var.b(ual.c(Math.max(0, i3), h5h.g(jC2)));
                dq4.s(q0hVar, h5h.g(jB2), h5h.f(jB2));
                break;
            default:
                h5h h5hVar = q0hVar.z;
                l42 l42Var = q0hVar.u;
                if (h5hVar != null) {
                    q0hVar.f(null);
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i < 0) {
                    i = 0;
                }
                long jB3 = rw6Var.b(ual.c(i2, i));
                int iU = zsk.u(h5h.g(jB3), 0, l42Var.length());
                int iU2 = zsk.u(h5h.f(jB3), 0, l42Var.length());
                if (iU != iU2) {
                    if (iU >= iU2) {
                        q0hVar.e(iU2, iU, null);
                    } else {
                        q0hVar.e(iU, iU2, null);
                    }
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ tw6(int i, int i2, rw6 rw6Var, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
        this.v = rw6Var;
    }
}
