package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final class t81 {
    public static final s81 a = new s81(25165824);
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final da3 c = bv3.a(i53.G(jn4.q(), xc4.a));

    public static rt6 a(w81 w81Var, int i, boolean z, boolean z2) {
        w81Var.getClass();
        return (rt6) a.get(new r81(w81Var, i, z, z2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object b(w81 w81Var, int i, boolean z, float f, la3 la3Var) {
        rt6 rt6VarA = a(w81Var, i, z, false);
        if (rt6VarA != null) {
            return rt6VarA;
        }
        r81 r81Var = new r81(w81Var, i, z, false);
        final p81 p81Var = new p81(w81Var, i, z, f);
        Object objComputeIfAbsent = b.computeIfAbsent(r81Var, new Function() { // from class: q81
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (zy3) p81Var.j(obj);
            }
        });
        objComputeIfAbsent.getClass();
        zy3 zy3Var = (zy3) objComputeIfAbsent;
        ((da7) zy3Var).W(new z(r81Var, zy3Var, (byte) 21));
        return zy3Var.T(la3Var);
    }

    public static rt6 c(w81 w81Var, int i, boolean z, float f, boolean z2) {
        w81Var.getClass();
        rt6 rt6VarA = a(w81Var, i, z, z2);
        if (rt6VarA != null) {
            return rt6VarA;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w71.d(w81Var, i, z, 0.0f, z2, f), i, i, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        hv hvVar = new hv(bitmapCreateBitmap);
        a.put(new r81(w81Var, i, z, z2), hvVar);
        return hvVar;
    }
}
