package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes.dex */
public abstract class wid {
    public static final zj7 a;
    public static final zj7 b;
    public static final zj7 c;
    public static final zj7 d;
    public static final zj7 e;
    public static final zj7 f;
    public static final zj7 g;
    public static final zj7 h;
    public static final zj7 i;
    public static final zj7 j;
    public static final zj7 k;
    public static final zj7 l;
    public static final zj7 m;
    public static final zj7 n;
    public static final zj7 o;

    static {
        n9a n9aVar = new n9a((byte) 28);
        ip7 ip7Var = ip7.u;
        a = e77.H(ip7Var, n9aVar);
        b = e77.H(ip7Var, new vid((byte) 0));
        c = e77.H(ip7Var, new vid((byte) 5));
        d = e77.H(ip7Var, new vid((byte) 6));
        e = e77.H(ip7Var, new vid((byte) 7));
        f = e77.H(ip7Var, new vid((byte) 8));
        g = e77.H(ip7Var, new vid((byte) 10));
        h = e77.H(ip7Var, new vid((byte) 11));
        e77.H(ip7Var, new vid((byte) 12));
        i = e77.H(ip7Var, new vid((byte) 13));
        j = e77.H(ip7Var, new vid((byte) 9));
        k = e77.H(ip7Var, new vid((byte) 14));
        l = e77.H(ip7Var, new vid((byte) 15));
        m = e77.H(ip7Var, new vid((byte) 16));
        n = e77.H(ip7Var, new vid((byte) 17));
        e77.H(ip7Var, new vid((byte) 18));
        o = e77.H(ip7Var, new vid((byte) 19));
        e77.H(ip7Var, new vid((byte) 20));
        e77.H(ip7Var, new vid((byte) 21));
        e77.H(ip7Var, new n9a((byte) 29));
        e77.H(ip7Var, new vid((byte) 1));
        e77.H(ip7Var, new vid((byte) 2));
        e77.H(ip7Var, new vid((byte) 3));
        e77.H(ip7Var, new vid((byte) 4));
    }

    public static final vv a(boolean z, boolean z2) {
        sjb sjbVar;
        if (z2) {
            sjbVar = z ? (sjb) g.getValue() : (sjb) h.getValue();
        } else {
            sjbVar = z ? (sjb) a.getValue() : (sjb) f.getValue();
        }
        return zid.b(sjbVar, new String[]{"content"}, new RenderEffect[]{null});
    }

    public static final vv b(boolean z, boolean z2, RenderEffect renderEffect) {
        sjb sjbVar;
        if (z) {
            sjbVar = z2 ? (sjb) m.getValue() : (sjb) l.getValue();
        } else {
            sjbVar = z2 ? (sjb) k.getValue() : (sjb) j.getValue();
        }
        return zid.b(sjbVar, new String[]{"content"}, new RenderEffect[]{renderEffect});
    }

    public static final void c(yid yidVar, long j2, long j3, long j4, float f2, float f3, mb3 mb3Var) {
        yidVar.c("sampleSize", Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
        yidVar.c("materialOrigin", Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
        yidVar.c("materialSize", Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)));
        yidVar.d(f2, "sampleStep");
        yidVar.d(f3, "edgeSoftness");
        yidVar.a("cornerRadii", mb3Var.a, mb3Var.b, mb3Var.c, mb3Var.d);
    }

    public static final void d(yid yidVar, hy5 hy5Var, s7e s7eVar, float f2, float f3) {
        hy5Var.getClass();
        long j2 = hy5Var.b;
        yidVar.c("sampleSize", f2, f3);
        yidVar.d(hy5Var.e ? 1.0f : 0.0f, "sourceIsOpaque");
        yidVar.c("materialOrigin", Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
        yidVar.d(s7eVar.a, "centerWeight");
        for (int i2 = 0; i2 < 20; i2++) {
            r7e r7eVar = (r7e) ql2.N0(i2, s7eVar.b);
            yidVar.d(r7eVar != null ? r7eVar.b() : 0.0f, bjb.C(i2, "offset"));
            yidVar.d(r7eVar != null ? r7eVar.c() : 0.0f, "weight" + i2);
        }
    }

    public static final void e(yid yidVar, jz5 jz5Var) {
        yidVar.c("interactionPosition", Float.intBitsToFloat((int) (jz5Var.a >> 32)), Float.intBitsToFloat((int) (jz5Var.a & 4294967295L)));
        yidVar.d(jz5Var.b, "interactionRadius");
    }

    public static final void f(yid yidVar, sz5 sz5Var, bg2 bg2Var) {
        jy5 jy5Var = sz5Var.a;
        c(yidVar, jy5Var.a, jy5Var.b, jy5Var.c, sz5Var.r, sz5Var.f, sz5Var.q);
        yidVar.d(sz5Var.b, "refractionStrength");
        yidVar.d(sz5Var.c, "refractionFoldStrength");
        yidVar.d(sz5Var.d, "ambientResponse");
        yidVar.d(sz5Var.g, "refractionHeight");
        yidVar.d(sz5Var.s, "edgeRefractionWidth");
        yidVar.d(sz5Var.h, "chromaticAberrationStrength");
        yidVar.d(sz5Var.i, "surfaceProfile");
        yidVar.d(sz5Var.j, "chromaticAberrationMode");
        yidVar.d(sz5Var.k, "contrast");
        yidVar.d(sz5Var.l, "whitePoint");
        yidVar.d(sz5Var.m, "chromaMultiplier");
        yidVar.d(sz5Var.n, "refractionScale");
        yidVar.d(sz5Var.o, "contentNormalBlend");
        yidVar.d(sz5Var.p, "fresnelExponent");
        yidVar.e("tintColor", sz5Var.e);
    }

    public static final void g(yid yidVar, i06 i06Var, bg2 bg2Var) {
        yidVar.getClass();
        i06Var.getClass();
        bg2Var.getClass();
        c(yidVar, i06Var.a, i06Var.b, i06Var.c, i06Var.d, i06Var.j, i06Var.k);
        yidVar.d(i06Var.e, "refractionStrength");
        yidVar.d(i06Var.f, "refractionFoldStrength");
        yidVar.d(i06Var.g, "refractionHeight");
        yidVar.d(i06Var.o, "edgeRefractionWidth");
        yidVar.d(i06Var.h, "refractionScale");
        yidVar.d(i06Var.i, "surfaceProfile");
        yidVar.d(i06Var.l, "detailWidth");
        yidVar.d(i06Var.m, "detailIntensity");
        yidVar.d(i06Var.n, "detailVisibility");
    }

    public static final void h(yid yidVar, z06 z06Var, bg2 bg2Var) {
        z06Var.getClass();
        jy5 jy5Var = z06Var.a;
        c(yidVar, jy5Var.a, jy5Var.b, jy5Var.c, z06Var.h, z06Var.e, z06Var.f);
        yidVar.d(z06Var.b, "specularIntensity");
        yidVar.e("edgeShadow", z06Var.c);
        yidVar.d(z06Var.d, "specularExponent");
        long j2 = z06Var.g;
        yidVar.c("lightPosition", Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }
}
