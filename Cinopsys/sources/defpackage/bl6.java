package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bl6 {
    public final ut5 a;
    public final /* synthetic */ byte b;

    public bl6(ut5 ut5Var, byte b) {
        this.b = b;
        this.a = ut5Var;
    }

    public final float a(float f, dh7 dh7Var, dh7 dh7Var2) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat((int) (dh7Var2.S(dh7Var, (((long) Float.floatToRawIntBits(((int) (dh7Var.a() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)) & 4294967295L));
            default:
                return Float.intBitsToFloat((int) (dh7Var2.S(dh7Var, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(((int) (dh7Var.a() & 4294967295L)) / 2.0f)) & 4294967295L)) >> 32));
        }
    }
}
