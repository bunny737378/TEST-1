package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Movie;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import com.cinopsys.movieshows.core.database.db.ModerationDatabase_Impl;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ok5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ ok5(sla slaVar, vla vlaVar) {
        this.q = (byte) 16;
        this.t = vlaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // defpackage.et5
    public final Object b() {
        eo3 eo3Var;
        r13 r13Var;
        Window window;
        ick jakVar;
        Object value;
        mx6 mx6VarH0;
        deb debVar;
        int i = 1;
        boolean z = true;
        File file = 0;
        Object obj = null;
        switch (this.q) {
            case 0:
                ((lk5) this.t).v1();
                return woi.a;
            case 1:
                ((ml5) this.t).f(yk5.a);
                return woi.a;
            case 2:
                sw5 sw5Var = (sw5) this.t;
                zv6 zv6Var = sw5Var.a;
                yra yraVar = sw5Var.b;
                zv6 zv6VarV = as4.V(zv6Var, true);
                try {
                    Movie movieDecodeStream = Movie.decodeStream(zv6VarV.Y().g0());
                    bv3.l(zv6VarV, null);
                    if (movieDecodeStream == null || movieDecodeStream.width() <= 0 || movieDecodeStream.height() <= 0) {
                        ds.r("Failed to decode GIF.");
                        return null;
                    }
                    m0a m0aVar = new m0a(movieDecodeStream, (movieDecodeStream.isOpaque() && ((Boolean) leg.q0(yraVar, ov6.h)).booleanValue()) ? Bitmap.Config.RGB_565 : p37.i(ov6.b(yraVar)) ? Bitmap.Config.ARGB_8888 : (Bitmap.Config) leg.q0(yraVar, ov6.b), yraVar.c);
                    w25 w25Var = wpa.z0;
                    if (((Number) leg.q0(yraVar, w25Var)).intValue() != -2) {
                        int iIntValue = ((Number) leg.q0(yraVar, w25Var)).intValue();
                        if (iIntValue < -1) {
                            ds.g(bjb.C(iIntValue, "Invalid repeatCount: "));
                            return null;
                        }
                        m0aVar.I = iIntValue;
                    }
                    et5 et5Var = (et5) leg.q0(yraVar, wpa.B0);
                    et5 et5Var2 = (et5) leg.q0(yraVar, wpa.C0);
                    if (et5Var != null || et5Var2 != null) {
                        m0aVar.w.add(new yvi(et5Var, et5Var2));
                    }
                    if (leg.q0(yraVar, wpa.A0) != null) {
                        w46.o();
                        return null;
                    }
                    m0aVar.J = null;
                    m0aVar.K = iib.q;
                    m0aVar.L = false;
                    m0aVar.invalidateSelf();
                    return new gv3(qgl.j(m0aVar), false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        bv3.l(zv6VarV, th);
                        throw th2;
                    }
                }
            case 3:
                ((cx5) this.t).g("");
                return woi.a;
            case 4:
                px5 px5Var = (px5) this.t;
                synchronized (px5.d) {
                    eo3 eo3Var2 = px5.f;
                    eo3Var = eo3Var2;
                    if (eo3Var2 == null) {
                        File fileM = rn3.M(px5Var.a, "GlanceAppWidgetManager");
                        file = fileM.exists() ? fileM : 0;
                        if (file != 0) {
                            file.delete();
                        }
                        Context context = px5Var.a;
                        hd7[] hd7VarArr = nx5.a;
                        opb opbVarA = px5.e.a(context, nx5.a[0]);
                        px5.f = opbVarA;
                        eo3Var = opbVarA;
                    }
                    break;
                }
                return eo3Var;
            case 5:
                return Boolean.valueOf(((yqd) this.t).c());
            case 6:
                pm6 pm6Var = (pm6) this.t;
                pm6Var.getClass();
                try {
                    pm6Var.O.p(2, 0, false);
                    break;
                } catch (IOException e) {
                    zx4 zx4Var = zx4.v;
                    pm6Var.c(zx4Var, zx4Var, e);
                }
                return woi.a;
            case 7:
                Object systemService = ((View) ((j27) this.t).t).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case 8:
                return ((j37) this.t).a.getSharedPreferences("install_referrer", 0);
            case 9:
                z57 z57Var = (z57) this.t;
                long jLongValue = ((Number) z57Var.t.b()).longValue();
                n1d n1dVar = new n1d();
                n1d n1dVar2 = new n1d();
                synchronized (z57Var.v) {
                    n1dVar.q = jLongValue - z57Var.x;
                    n1dVar2.q = 1000000000 / ((long) z57Var.w);
                }
                i53.A(z57Var.q, null, null, new d0(n1dVar, n1dVar2, z57Var, jLongValue, (ja3) null), 3);
                return woi.a;
            case 10:
                ii7 ii7Var = (ii7) this.t;
                if (!((Boolean) ii7Var.g.getValue()).booleanValue() && (r13Var = ii7Var.c) != null) {
                    r13Var.p();
                }
                return woi.a;
            case 11:
                return new BaseInputConnection(((fq7) this.t).a, false);
            case 12:
                float f = ((fb9) this.t).q;
                List<float[]> list = (List) hm3.c.getValue();
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                for (float[] fArr : list) {
                    ew ewVarA = hw.a();
                    int length = fArr.length / 2;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 == 0) {
                            ewVarA.j(fArr[0] * f, fArr[1] * f);
                        } else {
                            int i3 = i2 << 1;
                            ewVarA.i(fArr[i3] * f, fArr[i3 + 1] * f);
                        }
                    }
                    ewVarA.f();
                    arrayList.add(ewVarA);
                }
                return arrayList;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new lq9((ModerationDatabase_Impl) this.t);
            case 14:
                ArrayList arrayList2 = (ArrayList) ((bm2) this.t).v;
                if (!arrayList2.isEmpty()) {
                    Object obj2 = arrayList2.get(0);
                    float fB = ((p3b) obj2).a.b();
                    int size = arrayList2.size() - 1;
                    if (1 <= size) {
                        while (true) {
                            Object obj3 = arrayList2.get(i);
                            float fB2 = ((p3b) obj3).a.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj2 = obj3;
                                fB = fB2;
                            }
                            if (i != size) {
                                i++;
                            }
                        }
                    }
                    obj = obj2;
                }
                p3b p3bVar = (p3b) obj;
                return Float.valueOf(p3bVar != null ? p3bVar.a.b() : 0.0f);
            case 15:
                return "Unexpected end of input: yet to parse ".concat(((lka) this.t).b());
            case 16:
                return woi.a;
            case 17:
                ry3 ry3Var = (ry3) ((qua) this.t);
                switch (ry3Var.a) {
                    case 0:
                        return (zs1) ry3Var.d;
                    default:
                        InputStream inputStream = (InputStream) ry3Var.d;
                        ac3 ac3Var = lyc.a;
                        ay3 ay3Var = xc4.a;
                        gx3 gx3Var = gx3.u;
                        bs1 bs1Var = cs1.a;
                        inputStream.getClass();
                        gx3Var.getClass();
                        bs1Var.getClass();
                        int i4 = tc7.a;
                        return new zxc(new r27(inputStream), gx3Var);
                }
            case 18:
                return Boolean.valueOf(((qgi) this.t).g());
            case 19:
                View view = (View) this.t;
                woi woiVar = woi.a;
                ViewParent parent = view.getParent();
                w64 w64Var = parent instanceof w64 ? (w64) parent : null;
                if (w64Var != null && (window = w64Var.getWindow()) != null) {
                    vgl vglVar = new vgl(view);
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 35) {
                        jakVar = new lak(window, vglVar);
                    } else if (i5 >= 30) {
                        jakVar = new kak(window, vglVar);
                    } else {
                        jakVar = i5 >= 26 ? new jak(window, vglVar) : new iak(window, vglVar);
                    }
                    jakVar.w0(false);
                    jakVar.v0(false);
                }
                return woiVar;
            case 20:
                return tb2.p(new StringBuilder("Unexpected end of input: yet to parse '"), ((xib) this.t).a, '\'');
            case 21:
                return Boolean.valueOf(nnb.m((nnb) this.t));
            case 22:
                wl3 wl3Var = (wl3) this.t;
                if (wl3Var != null) {
                    wl3Var.j(zmg.a);
                }
                return woi.a;
            case 23:
                v2 v2Var = ((i9c) this.t).a;
                if (v2Var == null || !v2Var.isEmpty()) {
                    Iterator<E> it = v2Var.iterator();
                    while (it.hasNext()) {
                        if (((nx4) it.next()).c != null) {
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 24:
                return Float.valueOf(((int) (((vjg) ((omb) this.t)).Q >> 32)) / 10.0f);
            case 25:
                ((n6d) this.t).e(c6d.a);
                return woi.a;
            case 26:
                i7d i7dVar = (i7d) this.t;
                wv0 wv0Var = i7dVar.b;
                boolean zBooleanValue = ((Boolean) i7dVar.h.q.getValue()).booleanValue();
                mx6 mx6VarH1 = ayc.h0(eyb.a);
                n5g n5gVar = i7dVar.f;
                do {
                    value = n5gVar.getValue();
                    g7d g7dVar = (g7d) value;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : mx6VarH1) {
                        if (i7dVar.e((cyb) obj4, wv0Var, zBooleanValue)) {
                            arrayList3.add(obj4);
                        }
                    }
                    mx6VarH0 = ayc.h0(arrayList3);
                    debVar = deb.v;
                    g7dVar.getClass();
                } while (!n5gVar.i(value, g7d.a(mx6VarH1, mx6VarH0, debVar)));
                i53.A(e9e.r(i7dVar), null, null, new l26(i7dVar, file, (byte) 18), 3);
                return woi.a;
            case 27:
                e8d e8dVar = (e8d) this.t;
                n5g n5gVar2 = e8dVar.c;
                wv0 wv0Var2 = ((d8d) n5gVar2.getValue()).d;
                d8d d8dVar = (d8d) n5gVar2.getValue();
                ws4 ws4Var = ytc.a;
                mx6 mx6VarH2 = ayc.h0(ws4Var);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : ws4Var) {
                    if (((xtc) obj5) != xtc.D || wv0Var2 != wv0.u) {
                        arrayList4.add(obj5);
                    }
                }
                n5gVar2.n(null, d8d.a(d8dVar, mx6VarH2, ayc.h0(arrayList4), deb.v, 8));
                i53.A(e9e.r(e8dVar), null, null, new l26(e8dVar, file, (byte) 19), 3);
                return woi.a;
            case 28:
                ((wzd) this.t).z(awd.a);
                return woi.a;
            default:
                return this.t;
        }
    }

    public /* synthetic */ ok5(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
