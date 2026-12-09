package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ga1 {
    public static final float[] a = shg.g;
    public static final float[] b = {0.70620656f, -0.70620656f, 0.05044333f};
    public static final ea1 c = new ea1(c(0.97f, 0.72f, 0.55f), c(0.93f, 0.64f, 0.45f), c(0.66f, 0.31f, 0.13f), c(0.3f, 0.2f, 0.15f), 1.75f, 1.25f);
    public static final ea1 d = new ea1(c(0.92f, 0.93f, 0.95f), c(0.88f, 0.9f, 0.93f), c(0.42f, 0.49f, 0.58f), c(0.27f, 0.28f, 0.3f), 1.75f, 1.25f);
    public static final ea1 e = new ea1(c(1.0f, 0.85f, 0.55f), c(1.0f, 0.78f, 0.42f), c(0.98f, 0.55f, 0.1f), c(0.34f, 0.25f, 0.12f), 1.7f, 1.25f);
    public static final ea1 f = new ea1(c(0.72f, 0.88f, 0.94f), c(0.88f, 0.93f, 0.97f), new fa1(1, new float[]{0.12f, 0.62f, 0.7f}, 0.06f), c(0.25f, 0.3f, 0.33f), 1.8f, 1.25f);
    public static final ea1 g = new ea1(c(0.6f, 0.72f, 1.0f), c(0.52f, 0.64f, 0.96f), c(0.14f, 0.24f, 0.72f), c(0.18f, 0.2f, 0.3f), 1.7f, 1.25f);
    public static final ea1 h = new ea1(c(0.6f, 0.95f, 0.75f), c(0.5f, 0.88f, 0.66f), c(0.06f, 0.46f, 0.24f), c(0.15f, 0.24f, 0.19f), 1.7f, 1.25f);
    public static final ea1 i = new ea1(c(0.8f, 0.3f, 0.38f), c(0.96f, 0.5f, 0.56f), c(0.66f, 0.08f, 0.16f), c(0.3f, 0.14f, 0.16f), 1.5f, 1.25f);
    public static final ea1 j = new ea1(new fa1(3, new float[]{0.94f, 0.95f, 0.98f}, 0.0f), c(0.9f, 0.91f, 0.95f), new fa1(2, new float[]{0.0f, 0.0f, 0.0f}, 0.0f), c(0.28f, 0.28f, 0.32f), 1.8f, 1.3f);
    public static final ea1 k = new ea1(c(0.34f, 0.35f, 0.37f), c(0.4f, 0.41f, 0.43f), c(0.24f, 0.25f, 0.27f), c(0.14f, 0.14f, 0.15f), 1.5f, 1.1f);

    public static final void a(ArrayList arrayList, double d2, double d3, double d4, double d5) {
        arrayList.add(Double.valueOf(d2));
        arrayList.add(Double.valueOf(d3));
        arrayList.add(Double.valueOf(d4));
        arrayList.add(Double.valueOf(d5));
    }

    public static ea1 b(w81 w81Var) {
        w81Var.getClass();
        switch (w81Var.ordinal()) {
            case 0:
                return c;
            case 1:
                return d;
            case 2:
                return e;
            case 3:
                return f;
            case 4:
                return g;
            case 5:
                return i;
            case 6:
                return h;
            case 7:
                return j;
            case 8:
                return k;
            default:
                qp3.c();
                return null;
        }
    }

    public static fa1 c(float f2, float f3, float f4) {
        return new fa1(0, new float[]{f2, f3, f4}, 0.0f);
    }
}
