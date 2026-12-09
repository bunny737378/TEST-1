package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ma3 implements fje {
    public final float a;

    public ma3(float f) {
        this.a = f;
    }

    @Override // defpackage.fje
    public final uua a(long j, eh7 eh7Var, w04 w04Var) {
        eh7Var.getClass();
        w04Var.getClass();
        float fMin = Math.min(w04Var.y0(this.a), ysf.b(j) / 2.0f);
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        lhd lhdVarG0 = z6e.g0(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), new ub3(fMin, 0.6f), null, Float.intBitsToFloat(i) / 2.0f, Float.intBitsToFloat(i2) / 2.0f, 8);
        ew ewVarA = hw.a();
        ListIterator listIterator = lhdVarG0.c.listIterator(0);
        int i3 = 0;
        while (true) {
            ow7 ow7Var = (ow7) listIterator;
            if (!ow7Var.hasNext()) {
                ewVarA.f();
                return new rua(ewVarA);
            }
            Object next = ow7Var.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                bn1.b0();
                throw null;
            }
            rh3 rh3Var = (rh3) next;
            if (i3 == 0) {
                float[] fArr = rh3Var.a;
                ewVarA.j(fArr[0], fArr[1]);
            }
            float[] fArr2 = rh3Var.a;
            ewVarA.g(fArr2[2], fArr2[3], fArr2[4], fArr2[5], rh3Var.a(), rh3Var.b());
            i3 = i4;
        }
    }
}
