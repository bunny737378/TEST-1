package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dg2 implements fje {
    public static final dg2 b = new dg2(0);
    public static final dg2 c = new dg2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ dg2(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.fje
    public final uua a(long j, eh7 eh7Var, w04 w04Var) {
        switch (this.a) {
            case 0:
                float fB = ysf.b(j) / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L);
                return new tua(ayc.i(qgl.g(0L, j), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits));
            default:
                eh7Var.getClass();
                w04Var.getClass();
                ew ewVar = ((rua) new ma3(54.0f).a(j, eh7Var, w04Var)).a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L)) - 225.0f;
                ew ewVarA = hw.a();
                ew.a(ewVarA, qgl.f(30.0f, ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L));
                ew.a(ewVarA, qgl.f(30.0f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L)));
                ew ewVarA2 = hw.a();
                if (ewVarA2.k(ewVar, ewVarA, 0)) {
                    return new rua(ewVarA2);
                }
                ds.i("Path.combine() failed.  This may be due an invalid path; in particular, check for NaN values.");
                return null;
        }
    }
}
