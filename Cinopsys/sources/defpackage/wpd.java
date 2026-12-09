package defpackage;

import android.graphics.Shader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wpd extends pie {
    public final long c;
    public final long d;
    public final float e;
    public final float f;
    public final float g;

    public wpd(long j, long j2, float f, float f2, float f3) {
        this.c = j;
        this.d = j2;
        this.e = f;
        this.f = f2;
        this.g = f3;
    }

    @Override // defpackage.pie
    public final Shader b(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        float f = this.e;
        float f2 = this.g;
        float f3 = this.f;
        float fMax = Math.max(fIntBitsToFloat - f, f2 + f3);
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(fMax - (f3 * 2.0f))) & 4294967295L;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((f / 2.0f) + fMax)) & 4294967295L;
        List list = n86.n;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            arrayList.add(new wl2(rn3.G(this.c, this.d, cg5.a(2.0f, fFloatValue, 3.0f, fFloatValue * fFloatValue))));
        }
        return v76.a(jFloatToRawIntBits, jFloatToRawIntBits2, arrayList, n86.n);
    }
}
