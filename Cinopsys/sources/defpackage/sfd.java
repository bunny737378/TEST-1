package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class sfd {
    public static final zk4 a = new zk4(new n9a((byte) 23), 0);
    public static final z13 b = new z13(new u3d((byte) 2));
    public static final fgd c;
    public static final fgd d;

    static {
        ned nedVar = in2.u;
        c = new fgd(true, Float.NaN, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), null, true);
        d = new fgd(false, Float.NaN, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), null, true);
    }

    public static fgd a(boolean z, float f, long j, fje fjeVar, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        boolean z2 = z;
        float f2 = (i & 2) != 0 ? Float.NaN : f;
        if ((i & 4) != 0) {
            j = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
        }
        long j2 = j;
        if ((i & 8) != 0) {
            fjeVar = null;
        }
        fje fjeVar2 = fjeVar;
        if (cf4.c(f2, Float.NaN) && ili.a(j2, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u)) && fjeVar2 == null) {
            return z2 ? c : d;
        }
        return new fgd(z2, f2, j2, fjeVar2, true);
    }
}
