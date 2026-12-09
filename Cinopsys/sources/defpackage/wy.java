package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wy implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public wy(yy5 yy5Var, jz5 jz5Var, uid uidVar) {
        this.q = (byte) 2;
        this.t = yy5Var;
        this.u = jz5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        long j;
        switch (this.q) {
            case 0:
                vy vyVar = (vy) this.t;
                xy xyVar = (xy) this.u;
                synchronized (vyVar.w) {
                    vyVar.y.remove(xyVar);
                }
                return woi.a;
            case 1:
                wyf wyfVar = (wyf) obj;
                synchronized (xyf.d) {
                    j = xyf.f;
                    xyf.f = 1 + j;
                }
                return new d4a(j, wyfVar, (gt5) this.t, (gt5) this.u);
            case 2:
                yid yidVar = (yid) obj;
                yidVar.getClass();
                yy5 yy5Var = (yy5) this.t;
                jz5 jz5Var = (jz5) this.u;
                zj7 zj7Var = wid.a;
                jy5 jy5Var = yy5Var.a;
                long j2 = jy5Var.b;
                yidVar.c("materialOrigin", Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
                long j3 = jy5Var.c;
                yidVar.c("materialSize", Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
                yidVar.d(yy5Var.b, "edgeSoftness");
                mb3 mb3Var = yy5Var.c;
                yidVar.a("cornerRadii", mb3Var.a, mb3Var.b, mb3Var.c, mb3Var.d);
                wid.e(yidVar, jz5Var);
                yidVar.d(jz5Var.c, "interactionLightingIntensity");
                return woi.a;
            default:
                Throwable th = (Throwable) obj;
                if (th instanceof ldk) {
                    o78 o78Var = (o78) this.t;
                    o78Var.c.compareAndSet(-256, ((ldk) th).q);
                }
                ((h78) this.u).cancel(false);
                return woi.a;
        }
    }

    public /* synthetic */ wy(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
