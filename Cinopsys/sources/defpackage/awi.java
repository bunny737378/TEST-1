package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class awi {
    public static final long a = h63.b(0, 0, 0, 0, 5);
    public static final /* synthetic */ int b = 0;

    public static final mj0 a(uu5 uu5Var) {
        if (!((Boolean) uu5Var.k(e37.a)).booleanValue()) {
            uu5Var.i0(2019088453);
            uu5Var.r(false);
            return null;
        }
        uu5Var.i0(2019030948);
        mj0 mj0Var = (mj0) uu5Var.k(t88.a());
        uu5Var.r(false);
        return mj0Var;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public static final ytf b(u73 u73Var, uu5 uu5Var) {
        Object obj;
        Object obj2;
        boolean zI = e77.i(u73Var, s73.e);
        boolean zH = uu5Var.h(zI);
        Object objT = uu5Var.T();
        if (zH) {
            if (zI) {
                obj = ytf.g;
            } else {
                j63 j63Var = new j63();
                j63Var.q = a;
                j63Var.t = new ArrayList();
                obj = j63Var;
            }
            Object obj3 = obj;
            uu5Var.t0(obj3);
            obj2 = obj3;
        } else {
            obj2 = objT;
            if (objT == a13.a) {
                if (zI) {
                    obj = ytf.g;
                } else {
                    j63 j63Var2 = new j63();
                    j63Var2.q = a;
                    j63Var2.t = new ArrayList();
                    obj = j63Var2;
                }
                Object obj4 = obj;
                uu5Var.t0(obj4);
                obj2 = obj4;
            }
        }
        return (ytf) obj2;
    }

    public static final kv6 c(Object obj, uu5 uu5Var) {
        uu5Var.i0(1319639034);
        if (obj instanceof kv6) {
            uu5Var.i0(1530875884);
            kv6 kv6Var = (kv6) obj;
            uu5Var.r(false);
            uu5Var.r(false);
            return kv6Var;
        }
        uu5Var.i0(1530915130);
        Context context = (Context) uu5Var.k(st.b);
        boolean zG = uu5Var.g(context) | uu5Var.g(obj);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            hv6 hv6Var = new hv6(context);
            hv6Var.c = obj;
            objT = hv6Var.a();
            uu5Var.t0(objT);
        }
        kv6 kv6Var2 = (kv6) objT;
        uu5Var.r(false);
        uu5Var.r(false);
        return kv6Var2;
    }

    public static final long d(long j) {
        return (((long) ul8.R(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) ul8.R(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
    }

    public static void e(String str) {
        throw new IllegalArgumentException(cg5.n("Unsupported type: ", str, ". ", lra.p("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }

    public static final void f(kv6 kv6Var) {
        Object obj = kv6Var.b;
        if (obj instanceof hv6) {
            ds.i("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
            return;
        }
        if (obj instanceof rt6) {
            e("ImageBitmap");
            throw null;
        }
        if (obj instanceof jw6) {
            e("ImageVector");
            throw null;
        }
        if (obj instanceof h3b) {
            e("Painter");
            throw null;
        }
        if (kv6Var.c != null) {
            ds.i("request.target must be null.");
        } else {
            if (((ss7) leg.p0(kv6Var, ov6.e)) == null) {
                return;
            }
            ds.i("request.lifecycle must be null.");
        }
    }
}
