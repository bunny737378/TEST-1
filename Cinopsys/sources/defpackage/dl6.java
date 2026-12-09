package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dl6 implements fje {
    public static final dl6 b = new dl6(0);
    public static final dl6 c = new dl6(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ dl6(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.fje
    public final uua a(long j, eh7 eh7Var, w04 w04Var) {
        switch (this.a) {
            case 0:
                float fN0 = w04Var.N0(30.0f);
                return new sua(new b1d(0.0f, -fN0, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + fN0));
            case 1:
                float fN1 = w04Var.N0(30.0f);
                return new sua(new b1d(-fN1, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + fN1, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new sua(qgl.g(0L, j));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
