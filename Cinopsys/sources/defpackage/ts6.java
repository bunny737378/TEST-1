package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ts6 {
    public static final Map a;

    static {
        Map mapSynchronizedMap = Collections.synchronizedMap(new IdentityHashMap());
        mapSynchronizedMap.getClass();
        a = mapSynchronizedMap;
    }

    public static final void a(ywi ywiVar, ew ewVar, float[] fArr) {
        Path path = ewVar.a;
        List list = ywiVar.A;
        float f = ywiVar.v;
        float f2 = ywiVar.u;
        if (!list.isEmpty()) {
            ds.g(bjb.p("Clip paths are not supported: ", ywiVar.q));
            return;
        }
        float[] fArrA = vl8.a();
        if (fArr.length >= 16) {
            fArrA[0] = fArr[0];
            fArrA[1] = fArr[1];
            fArrA[2] = fArr[2];
            fArrA[3] = fArr[3];
            fArrA[4] = fArr[4];
            fArrA[5] = fArr[5];
            fArrA[6] = fArr[6];
            fArrA[7] = fArr[7];
            fArrA[8] = fArr[8];
            fArrA[9] = fArr[9];
            fArrA[10] = fArr[10];
            fArrA[11] = fArr[11];
            fArrA[12] = fArr[12];
            fArrA[13] = fArr[13];
            fArrA[14] = fArr[14];
            fArrA[15] = fArr[15];
        }
        vl8.i(ywiVar.y + f2, ywiVar.z + f, fArrA);
        vl8.f(fArrA, ywiVar.t);
        vl8.g(ywiVar.w, ywiVar.x, fArrA);
        vl8.i(-f2, -f, fArrA);
        ArrayList arrayList = ywiVar.B;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zwi zwiVar = (zwi) obj;
            if (zwiVar instanceof ywi) {
                a((ywi) zwiVar, ewVar, fArrA);
            } else {
                if (!(zwiVar instanceof cxi)) {
                    qp3.c();
                    return;
                }
                cxi cxiVar = (cxi) zwiVar;
                boolean z = cxiVar.u;
                String str = cxiVar.q;
                xo1 xo1Var = cxiVar.v;
                if (xo1Var != null && !(xo1Var instanceof h1g)) {
                    ds.g("Gradient fills are not supported: ".concat(str));
                    return;
                }
                if (!path.isEmpty()) {
                    if ((path.getFillType() == Path.FillType.EVEN_ODD) != z) {
                        ds.g("Mixed fill types: ".concat(str));
                        return;
                    }
                }
                ewVar.n(z ? 1 : 0);
                List list2 = cxiVar.t;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(list2);
                ew ewVarA = hw.a();
                v7h.r0(arrayList2, ewVarA);
                Matrix matrix = ewVarA.d;
                if (matrix == null) {
                    matrix = new Matrix();
                    ewVarA.d = matrix;
                }
                jn4.d0(matrix, fArrA);
                Path path2 = ewVarA.a;
                Matrix matrix2 = ewVarA.d;
                matrix2.getClass();
                path2.transform(matrix2);
                ew.b(ewVar, ewVarA);
            }
        }
    }

    public static final void b(ph4 ph4Var, jw6 jw6Var, long j, float f) {
        jw6Var.getClass();
        boolean z = jw6Var.i && ph4Var.getLayoutDirection() == eh7.t;
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            p26 p26Var = (p26) ai2VarE0.t;
            p26Var.E(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            if (z) {
                float f2 = f / 2.0f;
                p26Var.A(-1.0f, 1.0f, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            }
            float f3 = f / jw6Var.d;
            p26Var.A(f3, f3, 0L);
            Map map = a;
            Object obj = map.get(jw6Var);
            Object obj2 = obj;
            if (obj == null) {
                ew ewVarA = hw.a();
                a(jw6Var.f, ewVarA, vl8.a());
                map.put(jw6Var, ewVarA);
                obj2 = ewVarA;
            }
            ph4.d1(ph4Var, (ew) obj2, -4294967296L, 0.0f, null, 60);
        } finally {
            lra.v(ai2VarE0, jO);
        }
    }
}
