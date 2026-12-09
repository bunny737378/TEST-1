package defpackage;

import android.util.Log;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qz4 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ qz4(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        ja3 ja3Var = null;
        boolean z = true;
        z = true;
        byte b = 0;
        switch (this.q) {
            case 0:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                bm2 bm2Var = new bm2((byte) 16);
                pq6 pq6Var = new pq6(r1d.a(h01.class));
                pq6Var.L(r1d.a(a01.class), a01.Companion.serializer());
                pq6Var.L(r1d.a(d01.class), d01.Companion.serializer());
                pq6Var.L(r1d.a(qz0.class), qz0.Companion.serializer());
                pq6Var.L(r1d.a(xz0.class), xz0.Companion.serializer());
                pq6Var.L(r1d.a(tz0.class), tz0.Companion.serializer());
                pq6Var.L(r1d.a(g01.class), g01.Companion.serializer());
                pq6Var.g(bm2Var);
                ma7Var.e = new bm2(bm2Var.t, bm2Var.u, bm2Var.v, bm2Var.w, bm2Var.x, (byte) 15);
                ma7Var.b = false;
                return woi.a;
            case 1:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                return vz4.j.c(h01.Companion.serializer(), h01Var);
            case 2:
                String str = (String) obj;
                str.getClass();
                return (h01) vz4.j.b(h01.Companion.serializer(), str);
            case 3:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                return vz4.j.c(h01.Companion.serializer(), h01Var2);
            case 4:
                String str2 = (String) obj;
                str2.getClass();
                return (h01) vz4.j.b(h01.Companion.serializer(), str2);
            case 5:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new jsf(absolutePath);
            case 6:
                rc3 rc3Var = (rc3) obj;
                rc3Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", rc3Var);
                return akd.P;
            case 7:
                return obj;
            case 8:
                q16 q16Var = (q16) obj;
                q16Var.getClass();
                q16Var.i(tz5.i);
                q16Var.j(0.48f);
                q16Var.g(ky5.b);
                q16Var.b(0.15f);
                q16Var.h(ky5.c);
                q16Var.e(0.0f);
                hjg hjgVar = ky5.e;
                hjgVar.getClass();
                q16Var.a.k = hjgVar;
                wa2 wa2Var = ky5.f;
                wa2Var.getClass();
                r16 r16Var = q16Var.a;
                r16Var.l = wa2Var;
                q16Var.f(0.0f);
                q16Var.k(0.55f);
                q16Var.d(1.5f);
                r16Var.q = 0.15f;
                qgl.f0(24.0f, "specularExponent");
                r16Var.r = 24.0f;
                qgl.f0(3.0f, "fresnelExponent");
                r16Var.s = 3.0f;
                return woi.a;
            case 9:
                q16 q16Var2 = (q16) obj;
                q16Var2.getClass();
                q16Var2.j(0.38f);
                q16Var2.g(wl2.c(0.32f, -72057594037927936L));
                q16Var2.b(0.08f);
                q16Var2.f(0.08f);
                q16Var2.k(-0.22f);
                q16Var2.d(1.1f);
                return woi.a;
            case 10:
                q16 q16Var3 = (q16) obj;
                q16Var3.getClass();
                q16Var3.i(tz5.j);
                q16Var3.j(0.55f);
                q16Var3.g(wl2.c(0.1f, -72057594037927936L));
                q16Var3.b(0.42f);
                q16Var3.h(1.0f);
                q16Var3.e(0.04f);
                hjg hjgVar2 = hjg.q;
                r16 r16Var2 = q16Var3.a;
                r16Var2.k = hjgVar2;
                r16Var2.l = wa2.q;
                q16Var3.f(0.08f);
                q16Var3.k(0.17f);
                q16Var3.d(1.05f);
                r16Var2.q = 0.1f;
                qgl.f0(16.0f, "specularExponent");
                r16Var2.r = 16.0f;
                qgl.f0(2.5f, "fresnelExponent");
                r16Var2.s = 2.5f;
                return woi.a;
            case 11:
                q16 q16Var4 = (q16) obj;
                q16Var4.getClass();
                q16Var4.j(0.42f);
                q16Var4.g(wl2.c(0.25f, -72057594037927936L));
                q16Var4.b(0.22f);
                q16Var4.f(0.12f);
                q16Var4.k(-0.18f);
                q16Var4.d(1.0f);
                return woi.a;
            case 12:
                cz5 cz5Var = (cz5) obj;
                cz5Var.getClass();
                cz5Var.c = new t06(0.55f, cz5Var.a, cz5Var.b);
                if (1.3f > Float.MAX_VALUE || 1.3f < 0.0f || 1.3f > 2.0f) {
                    ds.g(lra.p("refractionMultiplier", " must be ", "finite and in 0f..2f"));
                    return null;
                }
                x3g x3gVar = cz5Var.a;
                x3g x3gVar2 = cz5Var.b;
                cz5Var.d = new t06(1.3f, x3gVar, x3gVar2);
                cz5Var.e = new t06(0.015f, x3gVar, x3gVar2);
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                synchronized (xyf.d) {
                    List list = xyf.j;
                    int size = list.size();
                    while (b < size) {
                        ((gt5) list.get(b)).j(obj);
                        b++;
                    }
                }
                return woi.a;
            case 14:
                return woi.a;
            case 15:
                ph4.H0((ph4) obj, 0L, 0L, 0L, 0.0f, null, 0, 126);
                return woi.a;
            case 16:
                w96 w96Var = (w96) obj;
                w96Var.getClass();
                float f = w96Var.b;
                if (f >= 1.0f || f == -1.0f) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 17:
                w96 w96Var2 = (w96) obj;
                w96Var2.getClass();
                return Boolean.valueOf(!(w96Var2.b == -1.0f));
            case 18:
                w96 w96Var3 = (w96) obj;
                w96Var3.getClass();
                float f2 = w96Var3.b;
                if (f2 >= 0.5f || f2 == -1.0f) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 19:
                ((sh9) obj).getClass();
                return woi.a;
            case 20:
                ac4 ac4Var = (ac4) obj;
                ac4Var.getClass();
                return ac4Var.b();
            case 21:
                ((qh9) obj).getClass();
                return woi.a;
            case 22:
                ((qh9) obj).getClass();
                return woi.a;
            case 23:
                ((uc2) obj).getClass();
                return woi.a;
            case 24:
                return ((ka4) obj).a;
            case 25:
                return ((qh9) obj).a;
            case 26:
                return ((qh9) obj).a;
            case 27:
                zh2 zh2Var = (zh2) obj;
                zh2Var.getClass();
                ym6 ym6Var = (ym6) zh2Var.b;
                List listJ1 = ql2.j1(ym6Var.a);
                List listJ2 = ql2.j1(ym6Var.b);
                zh2Var.a(pp6.M, new bn6(ym6Var.c, (ja3) null));
                zh2Var.a(pp6.L, new ci5((Object) listJ1, ja3Var, (byte) 5));
                zh2Var.a(pp6.K, new cn6(listJ2, ja3Var, b));
                zh2Var.a(pp6.J, new cn6(listJ2, ja3Var, z ? (byte) 1 : (byte) 0));
                return woi.a;
            case 28:
                jn6 jn6Var = (jn6) obj;
                jn6Var.getClass();
                ff8 ff8Var = uy3.a;
                int i = 3;
                jn6Var.v.f(ap6.l, new sy3(i, ja3Var, b));
                ap6 ap6Var = jn6Var.w;
                p26 p26Var = ap6.o;
                ap6Var.f(p26Var, new ty3(jn6Var, null));
                ap6Var.f(p26Var, new sy3(i, ja3Var, z ? (byte) 1 : (byte) 0));
                return woi.a;
            default:
                obj.getClass();
                return woi.a;
        }
    }
}
