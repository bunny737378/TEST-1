package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mm1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xqe t;

    public /* synthetic */ mm1(xqe xqeVar, byte b) {
        this.q = b;
        this.t = xqeVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        xqe xqeVar = this.t;
        switch (b) {
            case 0:
                ((Float) obj).getClass();
                return Float.valueOf(((Number) xqeVar.b.b()).floatValue());
            case 1:
                xcd xcdVar = (xcd) obj;
                jr jrVar = xqeVar.e;
                float fH = jrVar.j.h();
                float fE = jrVar.c().e();
                float f = fH < fE ? fE - fH : 0.0f;
                xcdVar.p(f > 0.0f ? (Float.intBitsToFloat((int) (xcdVar.I & 4294967295L)) + f) / Float.intBitsToFloat((int) (xcdVar.I & 4294967295L)) : 1.0f);
                xcdVar.v(v7h.I(0.5f, 0.0f));
                return woiVar;
            default:
                xcd xcdVar2 = (xcd) obj;
                jr jrVar2 = xqeVar.e;
                float fH2 = jrVar2.j.h();
                float fE2 = jrVar2.c().e();
                float f2 = fH2 < fE2 ? fE2 - fH2 : 0.0f;
                xcdVar2.p(f2 > 0.0f ? 1.0f / ((Float.intBitsToFloat((int) (xcdVar2.I & 4294967295L)) + f2) / Float.intBitsToFloat((int) (xcdVar2.I & 4294967295L))) : 1.0f);
                xcdVar2.v(v7h.I(0.5f, 0.0f));
                return woiVar;
        }
    }
}
