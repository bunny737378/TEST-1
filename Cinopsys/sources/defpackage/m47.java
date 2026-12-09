package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class m47 {
    public static final z2a a = new z2a(0);

    public static final z2a a(int... iArr) {
        z2a z2aVar = new z2a(iArr.length);
        int i = z2aVar.b;
        if (i < 0) {
            p7b.p0("");
            throw null;
        }
        if (iArr.length == 0) {
            return z2aVar;
        }
        z2aVar.b(iArr.length + i);
        int[] iArr2 = z2aVar.a;
        int i2 = z2aVar.b;
        if (i != i2) {
            ze0.y0(iArr.length + i, i, i2, iArr2, iArr2);
        }
        ze0.C0(i, 0, 12, iArr, iArr2);
        z2aVar.b += iArr.length;
        return z2aVar;
    }
}
