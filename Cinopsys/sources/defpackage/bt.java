package defpackage;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bt extends fu5 implements et5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x018d A[Catch: all -> 0x027e, TryCatch #3 {all -> 0x027e, blocks: (B:37:0x00a2, B:39:0x00a6, B:41:0x00b8, B:43:0x00c2, B:45:0x00d1, B:46:0x00d9, B:48:0x00df, B:49:0x00f2, B:50:0x00f7, B:52:0x00ff, B:53:0x0105, B:55:0x010b, B:56:0x011f, B:58:0x0125, B:60:0x0131, B:62:0x0148, B:63:0x0151, B:65:0x015a, B:67:0x017d, B:70:0x0185, B:75:0x0194, B:76:0x0198, B:77:0x019f, B:73:0x018d, B:78:0x01a0, B:80:0x01a4, B:82:0x01aa, B:84:0x01b0, B:91:0x01e8, B:96:0x01f3, B:97:0x01f6, B:98:0x01f7, B:99:0x0210, B:101:0x0216, B:102:0x0224, B:104:0x022b, B:106:0x0231, B:107:0x0235, B:109:0x023d, B:111:0x0242, B:113:0x0247, B:114:0x024a, B:115:0x024b, B:116:0x0252, B:122:0x026e, B:117:0x0253, B:120:0x025b, B:121:0x0269, B:85:0x01b4, B:87:0x01bd, B:88:0x01d4, B:90:0x01e5, B:93:0x01ec, B:94:0x01f1, B:108:0x0239), top: B:158:0x00a2, inners: #0, #1 }] */
    @Override // defpackage.et5
    public final Object b() throws Exception {
        ContentCaptureSession contentCaptureSessionD;
        x96 x96Var;
        k3b k3bVar;
        acd acdVar;
        byte b = this.z;
        woi woiVar = woi.a;
        Object obj = this.t;
        switch (b) {
            case 0:
                gt gtVar = (gt) obj;
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    w4.e(gtVar);
                }
                if (i < 29 || (contentCaptureSessionD = es.d(gtVar)) == null) {
                    return null;
                }
                return x63.g(contentCaptureSessionD, gtVar);
            case 1:
                ((fg3) obj).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                return Boolean.valueOf(xcg.K0(name, "Firebase Background Thread #", false));
            case 2:
                return Boolean.valueOf(((rk5) obj).M.A1(7));
            case 3:
                ((w86) obj).b();
                return woiVar;
            case 4:
                ((qy5) obj).f();
                return woiVar;
            case 5:
                ((qy5) obj).f();
                return woiVar;
            case 6:
                ((qy5) obj).f();
                return woiVar;
            case 7:
                ((qy5) obj).f();
                return woiVar;
            case 8:
                ((qy5) obj).f();
                return woiVar;
            case 9:
                c96 c96Var = (c96) obj;
                c96Var.getClass();
                ca6 ca6Var = ca6.a;
                Trace.beginSection("HazeEffectNode-updateConfiguration");
                try {
                    if (c96Var.F) {
                        c96Var.x0 = ((View) bki.p(c96Var, st.f)).getWindowId();
                        ea6 ea6Var = c96Var.J;
                        if (ea6Var != null) {
                            kzf kzfVar = ea6Var.a;
                            if (!c96Var.b2(kzfVar)) {
                                c96Var.A0 = ql2.y1(kzfVar);
                                if (c96Var.B0.length < kzfVar.size()) {
                                    c96Var.B0 = new int[kzfVar.size()];
                                }
                                int size = kzfVar.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    c96Var.B0[i2] = ((s76) kzfVar.get(i2)).j.h();
                                }
                                c96Var.I |= 16;
                            }
                            if (zsk.D(c96Var.I, 16)) {
                                Iterator it = c96Var.C0.iterator();
                                while (it.hasNext()) {
                                    ((s76) it.next()).l.remove((voa) c96Var.N0.getValue());
                                }
                                j96 j96VarT1 = c96Var.T1();
                                if (j96VarT1 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                da6 da6Var = j96VarT1.b;
                                if (e77.i(jn4.u(da6Var), ca6Var)) {
                                    o1d o1dVar = new o1d();
                                    ick.H0(c96Var, fa6.t, new ju0((Object) ea6Var, (Object) o1dVar, (byte) 14));
                                    x96Var = (x96) o1dVar.q;
                                } else {
                                    x96Var = null;
                                }
                                ArrayList arrayList = new ArrayList();
                                ListIterator listIterator = kzfVar.listIterator();
                                while (true) {
                                    r5g r5gVar = (r5g) listIterator;
                                    if (r5gVar.hasNext()) {
                                        s76 s76Var = (s76) r5gVar.next();
                                        Object value = s76Var.i.getValue();
                                        float fH = s76Var.h.h();
                                        w96 w96Var = new w96(fH, value);
                                        da6 da6VarU = jn4.u(da6Var);
                                        if (e77.i(da6VarU, ba6.a)) {
                                            k3bVar = new k3b(s76Var, w96Var);
                                        } else {
                                            if (!e77.i(da6VarU, ca6Var)) {
                                                throw new IllegalStateException("Unexpected base HazeSourceSelection");
                                            }
                                            if (x96Var == null || fH < x96Var.H) {
                                                k3bVar = new k3b(s76Var, w96Var);
                                            } else {
                                                k3bVar = null;
                                            }
                                        }
                                        if (k3bVar != null) {
                                            arrayList.add(k3bVar);
                                        }
                                    } else {
                                        List list = arrayList;
                                        if (da6Var instanceof dd5) {
                                            syf syfVarR = xw2.r();
                                            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                                            syf syfVarU = xw2.u(syfVarR);
                                            try {
                                                o1d o1dVar2 = new o1d();
                                                pzf pzfVar = c96Var.l0;
                                                if (pzfVar == null) {
                                                    int i3 = c96Var.m0 + 1;
                                                    c96Var.m0 = i3;
                                                    pzf pzfVar2 = new pzf(new nvg((Object) c96Var, i3, (byte) 3));
                                                    c96Var.l0 = pzfVar2;
                                                    pzfVar2.e();
                                                    pzfVar = pzfVar2;
                                                }
                                                pzfVar.d(c96Var.n0, c96Var.o0, new ma0((Object) o1dVar2, (Object) arrayList, (Object) da6Var, (byte) 4));
                                                Object obj2 = o1dVar2.q;
                                                if (obj2 == null) {
                                                    e77.X("result");
                                                    throw null;
                                                }
                                                List list2 = (List) obj2;
                                                xw2.x(syfVarR, syfVarU, gt5VarE);
                                                list = list2;
                                            } catch (Throwable th) {
                                                xw2.x(syfVarR, syfVarU, gt5VarE);
                                                throw th;
                                            }
                                        }
                                        List listN1 = ql2.n1(list, new uoa((byte) 6));
                                        ArrayList arrayList2 = new ArrayList(rl2.t0(listN1, 10));
                                        Iterator it2 = listN1.iterator();
                                        while (it2.hasNext()) {
                                            arrayList2.add((s76) ((k3b) it2.next()).q);
                                        }
                                        c96Var.W1(arrayList2);
                                        if (!c96Var.M0) {
                                            syf syfVarR2 = xw2.r();
                                            gt5 gt5VarE2 = syfVarR2 != null ? syfVarR2.e() : null;
                                            syf syfVarU2 = xw2.u(syfVarR2);
                                            try {
                                                boolean zF1 = c96Var.F1();
                                                xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                                                if (!zF1) {
                                                    c96Var.z1();
                                                }
                                            } catch (Throwable th2) {
                                                xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                                                throw th2;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            j96 j96Var = c96Var.K;
                            i96 i96Var = i96.a;
                            mp4 mp4Var = mp4.q;
                            if (j96Var == i96Var) {
                                c96Var.A0 = mp4Var;
                                c96Var.W1(bn1.N(c96Var.E1()));
                            } else {
                                c96Var.A0 = mp4Var;
                                c96Var.W1(mp4Var);
                            }
                        }
                        c96Var.h2();
                        c96Var.d2();
                        c96Var.h0 = c96Var.L1();
                    }
                    Trace.endSection();
                    return woiVar;
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            case 10:
                ((c8b) obj).getClass();
                try {
                    ServiceLoader serviceLoaderLoad = ServiceLoader.load(b8b.class, b8b.class.getClassLoader());
                    serviceLoaderLoad.getClass();
                    lra.z(ql2.L0(serviceLoaderLoad));
                    acdVar = null;
                } catch (Throwable th4) {
                    acdVar = new acd(th4);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null) {
                    Log.e("[Purchases] - ERROR", "Failed to load a PaywallAssetWarmer implementation.", thA);
                    acdVar = null;
                }
                ee6.q(acdVar);
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    q8k.i(se8Var, new StringBuilder("[Purchases] - "), "No PaywallAssetWarmer found, so paywall asset warming is off (no RevenueCatUI dependency, or META-INF/services stripped by packaging).");
                }
                return null;
            case 11:
                tgd tgdVar = (tgd) obj;
                da3 da3Var = tgdVar.a;
                if (da3Var == null) {
                    e77.X("coroutineScope");
                    throw null;
                }
                bv3.j(da3Var, null);
                tgdVar.e();
                ngd ngdVar = tgdVar.c;
                if (ngdVar != null) {
                    ngdVar.f.close();
                    return woiVar;
                }
                e77.X("connectionManager");
                throw null;
            default:
                ugd ugdVar = (ugd) obj;
                da3 da3Var2 = ugdVar.a;
                if (da3Var2 == null) {
                    e77.X("coroutineScope");
                    throw null;
                }
                bv3.j(da3Var2, null);
                ugdVar.f();
                bm2 bm2Var = ugdVar.e;
                if (bm2Var != null) {
                    ((pgg) bm2Var.w).close();
                    return woiVar;
                }
                e77.X("connectionManager");
                throw null;
        }
    }
}
