package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ar implements hqd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ar(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.hqd
    public final float a(float f) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                dr drVar = (dr) obj2;
                float fE = drVar.d0.e(f);
                float fH = fE - drVar.d0.j.h();
                ((ir) obj).a(fE, 0.0f);
                return fH;
            case 1:
                nrd nrdVar = (nrd) obj2;
                if (Math.abs(f) == 0.0f || ((Boolean) nrdVar.h.b()).booleanValue()) {
                    return nrdVar.e(nrdVar.h(((krd) obj).a(2, nrdVar.f(nrdVar.i(f)))));
                }
                throw new eg5("The fling animation was cancelled", (byte) 0);
            default:
                jr jrVar = ((xqe) obj2).e;
                b4b b4bVar = jrVar.j;
                float fT = zsk.t((Float.isNaN(b4bVar.h()) ? 0.0f : b4bVar.h()) + f, jrVar.c().e(), jrVar.c().d());
                float fH2 = fT - jrVar.j.h();
                ((ir) obj).a(fT, 0.0f);
                return fH2;
        }
    }
}
