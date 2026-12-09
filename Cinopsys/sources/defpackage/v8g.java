package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v8g {
    public static final fyg a = new fyg(3.0f, 3.0f, 3.8f, 6.0f, 6.5f, 4.5f);
    public static final fyg b = new fyg(4.5f, 4.5f, 5.5f, 6.5f, 7.0f, 7.0f);
    public static final List c = bn1.O(Float.valueOf(0.22f), Float.valueOf(0.4f), Float.valueOf(0.58f), Float.valueOf(0.78f));
    public static final float d = 57.295776f;

    public static final t8g a(u8g u8gVar) {
        long j;
        long j2;
        fyg fygVar;
        long jA;
        long j3 = u8gVar.d;
        long j4 = u8gVar.a;
        long jG = u8gVar.c;
        long j5 = u8gVar.b;
        fyg fygVar2 = u8gVar.g ? b : a;
        float f = fygVar2.c;
        float f2 = fygVar2.b;
        if (!u8gVar.f) {
            jG = rn3.G(j5, jG, 0.6f);
        }
        long j6 = jG;
        z56 z56Var = new z56(j6, ze0.M0(new wl2[]{null, new wl2(j5)}), fygVar2.b, u8gVar.e);
        long jA2 = z56Var.a(fygVar2.e, Float.MAX_VALUE, j4);
        long jA3 = z56Var.a(f2, f, -219507188563968L);
        long jY = bf3.y(1.0f, 1.12f, u8gVar.d, j6, u8gVar.e);
        float f3 = fygVar2.a;
        long jA4 = z56Var.a(f3, 0.3f + f3, j3);
        fyg fygVar3 = fygVar2;
        if (u8gVar.e) {
            j2 = j6;
            j = j5;
        } else {
            j = j6;
            j2 = j5;
        }
        long jC = wl2.c(0.8f, j);
        long j7 = j;
        ArrayList arrayListF1 = ql2.f1(ze0.M0(new wl2[]{new wl2(j6), null, new wl2(j5)}), bn1.O(new wl2(rn3.u(jC, -4294967296L)), new wl2(rn3.u(jC, -72057594037927936L))));
        long jU = rn3.u(wl2.c(0.08f, j3), j6);
        long jY2 = bf3.y(1.0f, 1.3f, u8gVar.d, j6, u8gVar.e);
        long jA5 = z56Var.a(6.0f, 6.3f, j3);
        float f4 = b(jA3)[0];
        double d2 = 200.0f / d;
        long jB = wl2.b(rn3.g(f4, ((float) Math.cos(d2)) * 0.14f, 0.14f * ((float) Math.sin(d2)), in2.x, 8), in2.e);
        long jA6 = z56Var.a(f2, f, jB);
        wl2 wl2Var = new wl2(jA6);
        if (b(jA6)[1] < 0.1f) {
            wl2Var = null;
        }
        if (wl2Var != null) {
            jA = wl2Var.a;
            fygVar = fygVar3;
        } else {
            fygVar = fygVar3;
            jA = z56Var.a(f2, fygVar.d, jB);
        }
        long j8 = u8gVar.d;
        List list = c;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new wl2(rn3.G(jY, jA4, ((Number) it.next()).floatValue())));
            jA = jA;
        }
        long j9 = jA;
        mx6 mx6VarH0 = ayc.h0(arrayList);
        long jK = j4;
        int i = 0;
        for (int size = arrayListF1.size(); i < size; size = size) {
            Object obj = arrayListF1.get(i);
            i++;
            jK = ick.K(bf3.e(jK), bf3.e(((wl2) obj).a), fygVar.f, u8gVar.e) << 32;
        }
        return new t8g(j6, jU, jY2, jY, jA4, jA5, jA3, j9, jA2, j8, mx6VarH0, jK, j7, j2, u8gVar.e);
    }

    public static final float[] b(long j) {
        long jB = wl2.b(j, in2.x);
        return new float[]{wl2.h(jB), (float) Math.sqrt((wl2.e(jB) * wl2.e(jB)) + (wl2.g(jB) * wl2.g(jB))), ((((float) Math.atan2(wl2.e(jB), wl2.g(jB))) * d) + 360.0f) % 360.0f};
    }
}
