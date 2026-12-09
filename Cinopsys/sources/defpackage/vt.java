package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.data.worker.SyncWorker;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vt extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt(mp3 mp3Var, mfc mfcVar, bm2 bm2Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 5;
        this.y = mp3Var;
        this.z = bm2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((vt) v((ja3) obj2, (vsb) obj)).x(woiVar);
            case 1:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((vt) v((ja3) obj2, (vsb) obj)).x(woiVar);
            case 3:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((vt) v((ja3) obj2, (jo3) obj)).x(woiVar);
            case 5:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((vt) v((ja3) obj2, (xk9) obj)).x(woiVar);
            case 7:
                return ((vt) v((ja3) obj2, (List) obj)).x(woiVar);
            case 8:
                return ((vt) v((ja3) obj2, (woi) obj)).x(woiVar);
            case 9:
                ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 10:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 15:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 24:
                return ((vt) v((ja3) obj2, (pfi) obj)).x(woiVar);
            case 25:
                return ((vt) v((ja3) obj2, (sgg) obj)).x(woiVar);
            case 26:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((vt) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                vt vtVar = new vt((pe8) obj2, ja3Var, (byte) 0);
                vtVar.y = obj;
                return vtVar;
            case 1:
                return new vt((byte) 1, ja3Var, this.y, obj2);
            case 2:
                vt vtVar2 = new vt((u32) obj2, ja3Var, (byte) 2);
                vtVar2.y = obj;
                return vtVar2;
            case 3:
                return new vt((byte) 3, ja3Var, this.y, obj2);
            case 4:
                vt vtVar3 = new vt((List) obj2, ja3Var, (byte) 4);
                vtVar3.y = obj;
                return vtVar3;
            case 5:
                return new vt((mp3) this.y, (mfc) null, (bm2) obj2, ja3Var);
            case 6:
                vt vtVar4 = new vt((mp3) obj2, ja3Var, (byte) 6);
                vtVar4.y = obj;
                return vtVar4;
            case 7:
                vt vtVar5 = new vt((ct4) obj2, ja3Var, (byte) 7);
                vtVar5.y = obj;
                return vtVar5;
            case 8:
                return new vt((byte) 8, ja3Var, this.y, obj2);
            case 9:
                return new vt((byte) 9, ja3Var, this.y, obj2);
            case 10:
                return new vt((byte) 10, ja3Var, this.y, obj2);
            case 11:
                return new vt((byte) 11, ja3Var, this.y, obj2);
            case 12:
                return new vt((byte) 12, ja3Var, this.y, obj2);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                vt vtVar6 = new vt((hp8) obj2, ja3Var, (byte) 13);
                vtVar6.y = obj;
                return vtVar6;
            case 14:
                return new vt((byte) 14, ja3Var, this.y, obj2);
            case 15:
                return new vt((byte) 15, ja3Var, this.y, obj2);
            case 16:
                return new vt((byte) 16, ja3Var, this.y, obj2);
            case 17:
                return new vt((byte) 17, ja3Var, this.y, obj2);
            case 18:
                return new vt((byte) 18, ja3Var, this.y, obj2);
            case 19:
                vt vtVar7 = new vt((ex) obj2, ja3Var, (byte) 19);
                vtVar7.y = obj;
                return vtVar7;
            case 20:
                return new vt((byte) 20, ja3Var, this.y, obj2);
            case 21:
                return new vt((byte) 21, ja3Var, this.y, obj2);
            case 22:
                return new vt((byte) 22, ja3Var, this.y, obj2);
            case 23:
                vt vtVar8 = new vt((gt5) obj2, ja3Var, (byte) 23);
                vtVar8.y = obj;
                return vtVar8;
            case 24:
                vt vtVar9 = new vt((dji) obj2, ja3Var, (byte) 24);
                vtVar9.y = obj;
                return vtVar9;
            case 25:
                vt vtVar10 = new vt((eji) obj2, ja3Var, (byte) 25);
                vtVar10.y = obj;
                return vtVar10;
            case 26:
                return new vt((byte) 26, ja3Var, this.y, obj2);
            case 27:
                return new vt((byte) 27, ja3Var, this.y, obj2);
            default:
                return new vt((byte) 28, ja3Var, this.y, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0205  */
    /* JADX WARN: Code duplicated, block: B:418:0x07c9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4 */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        NetworkCapabilities networkCapabilities;
        Object objB;
        Bitmap bitmapN0;
        ArrayList arrayList;
        int i;
        Object objE;
        Object acdVar;
        Object objB2;
        long j;
        Object objC;
        Object objF;
        byte b = 3;
        byte b2 = 12;
        char c = 2;
        byte b3 = 0;
        int i2 = 1;
        Object obj2 = null;
        switch (this.w) {
            case 0:
                pe8 pe8Var = (pe8) this.z;
                vsb vsbVar = (vsb) this.y;
                jc3 jc3Var = jc3.q;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    Object systemService = ((Context) pe8Var.q).getSystemService("connectivity");
                    systemService.getClass();
                    ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                    o1d o1dVar = new o1d();
                    ut utVar = new ut(pe8Var, o1dVar, vsbVar);
                    Network activeNetwork = connectivityManager.getActiveNetwork();
                    Network network = (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(12) || !networkCapabilities.hasCapability(16)) ? null : activeNetwork;
                    o1dVar.q = network;
                    vsbVar.j(Boolean.valueOf(network != null));
                    connectivityManager.registerDefaultNetworkCallback(utVar);
                    tt ttVar = new tt(connectivityManager, utVar, b3);
                    this.y = null;
                    this.x = true;
                    if (e77.l(vsbVar, ttVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 1:
                woi woiVar = woi.a;
                i01 i01Var = (i01) this.y;
                jc3 jc3Var2 = jc3.q;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    if (i01Var != null) {
                        this.x = true;
                        if (bf3.p(3000L, this) == jc3Var2) {
                            return jc3Var2;
                        }
                    }
                    return woiVar;
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ((gt5) this.z).j(i01Var);
                return woiVar;
            case 2:
                vsb vsbVar2 = (vsb) this.y;
                jc3 jc3Var3 = jc3.q;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    u32 u32Var = (u32) this.z;
                    this.y = null;
                    this.x = true;
                    if (u32Var.e(vsbVar2, this) == jc3Var3) {
                        return jc3Var3;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 3:
                Context context = (Context) this.y;
                jc3 jc3Var4 = jc3.q;
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    bzc bzcVarA = nsf.a(context);
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = (String) this.z;
                    hv6Var.c(s06.c(64, 64));
                    ov6.a(hv6Var);
                    kv6 kv6VarA = hv6Var.a();
                    this.x = true;
                    objB = bzcVarA.b(kv6VarA, this);
                    if (objB == jc3Var4) {
                        return jc3Var4;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB = obj;
                }
                qt6 qt6VarA = ((pv6) objB).a();
                if (qt6VarA != null && (bitmapN0 = qgl.n0(qt6VarA)) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    if (!bitmapN0.isRecycled()) {
                        arrayList3.add(bki.c);
                        arrayList2.add(byg.d);
                        arrayList2.add(byg.e);
                        arrayList2.add(byg.f);
                        arrayList2.add(byg.g);
                        arrayList2.add(byg.h);
                        arrayList2.add(byg.i);
                        int height = bitmapN0.getHeight() * bitmapN0.getWidth();
                        double dSqrt = height > 12544 ? Math.sqrt(12544.0d / ((double) height)) : -1.0d;
                        Bitmap bitmapCreateScaledBitmap = dSqrt <= 0.0d ? bitmapN0 : Bitmap.createScaledBitmap(bitmapN0, (int) Math.ceil(((double) bitmapN0.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmapN0.getHeight()) * dSqrt), false);
                        int width = bitmapCreateScaledBitmap.getWidth();
                        int height2 = bitmapCreateScaledBitmap.getHeight();
                        int[] iArr = new int[width * height2];
                        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
                        bm2 bm2Var = new bm2(iArr, arrayList3.isEmpty() ? null : (l3b[]) arrayList3.toArray(new l3b[arrayList3.size()]));
                        if (bitmapCreateScaledBitmap != bitmapN0) {
                            bitmapCreateScaledBitmap.recycle();
                        }
                        ArrayList arrayList4 = (ArrayList) bm2Var.v;
                        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                        rrf rrfVar = new rrf(0);
                        int size = arrayList4.size();
                        int i3 = Integer.MIN_VALUE;
                        m3b m3bVar = null;
                        for (int i4 = 0; i4 < size; i4++) {
                            m3b m3bVar2 = (m3b) arrayList4.get(i4);
                            int i5 = m3bVar2.e;
                            if (i5 > i3) {
                                m3bVar = m3bVar2;
                                i3 = i5;
                            }
                        }
                        int size2 = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            byg bygVar = (byg) arrayList2.get(i6);
                            float[] fArr = bygVar.c;
                            float[] fArr2 = bygVar.a;
                            int length = fArr.length;
                            float f = 0.0f;
                            char c2 = c;
                            float f2 = 0.0f;
                            for (int i7 = b3; i7 < length; i7++) {
                                float f3 = fArr[i7];
                                if (f3 > 0.0f) {
                                    f2 += f3;
                                }
                            }
                            if (f2 != 0.0f) {
                                int length2 = fArr.length;
                                for (int i8 = b3; i8 < length2; i8++) {
                                    float f4 = fArr[i8];
                                    if (f4 > 0.0f) {
                                        fArr[i8] = f4 / f2;
                                    }
                                }
                            }
                            int size3 = arrayList4.size();
                            int i9 = b3;
                            m3b m3bVar3 = obj2;
                            float f5 = 0.0f;
                            while (i9 < size3) {
                                float f6 = f;
                                m3b m3bVar4 = (m3b) arrayList4.get(i9);
                                float[] fArrB = m3bVar4.b();
                                float f7 = fArrB[i2];
                                byte b4 = b3;
                                float[] fArr3 = bygVar.b;
                                if (f7 < fArr2[b4] || f7 > fArr2[c2]) {
                                    arrayList = arrayList4;
                                    i = i2;
                                } else {
                                    float f8 = fArrB[c2];
                                    if (f8 < fArr3[b4] || f8 > fArr3[c2] || sparseBooleanArray.get(m3bVar4.d)) {
                                        arrayList = arrayList4;
                                        i = i2;
                                    } else {
                                        float[] fArrB2 = m3bVar4.b();
                                        i = i2;
                                        if (m3bVar != null) {
                                            i2 = m3bVar.e;
                                        }
                                        arrayList = arrayList4;
                                        float[] fArr4 = bygVar.c;
                                        float f9 = fArr4[b4];
                                        float fAbs = f9 > f6 ? (1.0f - Math.abs(fArrB2[i] - fArr2[i])) * f9 : f6;
                                        float f10 = fArr4[i];
                                        float fAbs2 = f10 > f6 ? (1.0f - Math.abs(fArrB2[c2] - fArr3[i])) * f10 : f6;
                                        float f11 = fArr4[c2];
                                        float f12 = fAbs + fAbs2 + (f11 > f6 ? (m3bVar4.e / i2) * f11 : f6);
                                        if (m3bVar3 == 0 || f12 > f5) {
                                            m3bVar3 = m3bVar4;
                                            f5 = f12;
                                        }
                                    }
                                }
                                i9++;
                                f = f6;
                                arrayList4 = arrayList;
                                i2 = i;
                                b3 = b4;
                                m3bVar3 = m3bVar3;
                            }
                            ArrayList arrayList5 = arrayList4;
                            byte b5 = b3;
                            boolean z5 = i2;
                            if (m3bVar3 != 0) {
                                sparseBooleanArray.append(m3bVar3.d, z5);
                            }
                            rrfVar.put(bygVar, m3bVar3);
                            i6++;
                            arrayList4 = arrayList5;
                            c = c2;
                            b3 = b5;
                            i2 = 1;
                            obj2 = null;
                        }
                        sparseBooleanArray.clear();
                        m3b m3bVar5 = (m3b) rrfVar.get(byg.e);
                        if (m3bVar5 != null) {
                            return m3bVar5;
                        }
                        m3b m3bVar6 = (m3b) rrfVar.get(byg.h);
                        return m3bVar6 == null ? m3bVar : m3bVar6;
                    }
                    ds.i("Bitmap is not valid");
                }
                return null;
            case 4:
                jo3 jo3Var = (jo3) this.y;
                jc3 jc3Var5 = jc3.q;
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    xw2 xw2Var = bn1.c;
                    List list = (List) this.z;
                    this.y = null;
                    this.x = true;
                    if (xw2Var.y(list, jo3Var, this) == jc3Var5) {
                        return jc3Var5;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 5:
                mp3 mp3Var = (mp3) this.y;
                jc3 jc3Var6 = jc3.q;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                lo3 lo3Var = new lo3((bm2) this.z, mp3Var, (ja3) null);
                this.x = true;
                Object objH = dtk.H(this, lo3Var);
                return objH == jc3Var6 ? jc3Var6 : objH;
            case 6:
                xk9 xk9Var = (xk9) this.y;
                jc3 jc3Var7 = jc3.q;
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    mp3 mp3Var2 = (mp3) this.z;
                    this.y = null;
                    this.x = true;
                    if (mp3Var2.e(xk9Var, this) == jc3Var7) {
                        return jc3Var7;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 7:
                List list2 = (List) this.y;
                jc3 jc3Var8 = jc3.q;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wu4 wu4Var = ((ct4) this.z).b;
                this.y = null;
                this.x = true;
                Object objI = wu4Var.i(list2, this);
                return objI == jc3Var8 ? jc3Var8 : objI;
            case 8:
                woi woiVar2 = woi.a;
                jc3 jc3Var9 = jc3.q;
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    o1d o1dVar2 = (o1d) this.y;
                    Object obj3 = o1dVar2.q;
                    if (obj3 != null) {
                        o1dVar2.q = null;
                        sg5 sg5Var = (sg5) this.z;
                        obj2 = obj3 != aka.a ? obj3 : null;
                        this.x = true;
                        if (sg5Var.m(obj2, this) == jc3Var9) {
                            return jc3Var9;
                        }
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar2;
            case 9:
                jc3 jc3Var10 = jc3.q;
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    l5g l5gVar = (l5g) ((pw2) this.y).q.k.getValue();
                    uo3 uo3Var = new uo3((x96) this.z, b);
                    this.x = true;
                    if (l5gVar.a(uo3Var, this) == jc3Var10) {
                        return jc3Var10;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                qp3.j();
                return null;
            case 10:
                qx3 qx3Var = (qx3) this.y;
                List list3 = (List) this.z;
                jc3 jc3Var11 = jc3.q;
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    if (((c4b) qx3Var.e.u).h() > list3.size() - 1) {
                        int size4 = list3.size() - 1;
                        int i10 = size4 >= 0 ? size4 : 0;
                        this.x = true;
                        if (u2b.u(qx3Var, i10, this) == jc3Var11) {
                            return jc3Var11;
                        }
                    }
                } else {
                    if (!z12) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 11:
                sn6 sn6Var = (sn6) this.y;
                jc3 jc3Var12 = jc3.q;
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                u97 u97Var = (u97) sn6Var.i().R(akd.H);
                if (!(u97Var != null ? u97Var.c() : false)) {
                    throw new uh2();
                }
                ty2 ty2Var = (ty2) this.z;
                this.x = true;
                Object objL = ((lna) sn6Var).l(ty2Var, this);
                return objL == jc3Var12 ? jc3Var12 : objL;
            case 12:
                q97 q97Var = (q97) this.y;
                ThreadLocal threadLocal = q97Var.b;
                jc3 jc3Var13 = jc3.q;
                boolean z14 = this.x;
                try {
                    if (!z14) {
                        d26.N(obj);
                        Object obj4 = threadLocal.get();
                        Boolean bool = Boolean.TRUE;
                        if (e77.i(obj4, bool)) {
                            ds.r("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                            return null;
                        }
                        threadLocal.set(bool);
                        eo3 eo3Var = q97Var.c;
                        rm3 rm3Var = new rm3(null, (gt5) this.z);
                        this.x = true;
                        objE = jn4.E(eo3Var, rm3Var, this);
                        if (objE == jc3Var13) {
                            return jc3Var13;
                        }
                    } else {
                        if (!z14) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objE = obj;
                    }
                    t3a t3aVar = (t3a) objE;
                    threadLocal.set(Boolean.FALSE);
                    return t3aVar;
                } catch (Throwable th) {
                    threadLocal.set(Boolean.FALSE);
                    throw th;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                woi woiVar3 = woi.a;
                jc3 jc3Var14 = jc3.q;
                boolean z15 = this.x;
                try {
                    if (!z15) {
                        d26.N(obj);
                        m29 m29Var = ((hp8) this.z).a;
                        this.y = null;
                        this.x = true;
                        objB2 = m29Var.b(this);
                        if (objB2 == jc3Var14) {
                            return jc3Var14;
                        }
                    } else {
                        if (!z15) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objB2 = obj;
                    }
                    acdVar = (n29) objB2;
                    break;
                } catch (Throwable th2) {
                    acdVar = new acd(th2);
                }
                boolean z16 = acdVar instanceof acd;
                Object obj5 = acdVar;
                if (z16) {
                    obj5 = null;
                }
                n29 n29VarA = (n29) obj5;
                if (n29VarA != null && !((hp8) this.z).e) {
                    n5g n5gVar = ((hp8) this.z).c;
                    long j2 = n29VarA.c;
                    gu3 gu3Var = gu3.a;
                    if (j2 <= q37.a.e().q) {
                        n29VarA = n29.a(n29VarA, n29VarA.b, gu3.x(), 2);
                    }
                    n5gVar.getClass();
                    n5gVar.n(null, n29VarA);
                }
                return woiVar3;
            case 14:
                jc3 jc3Var15 = jc3.q;
                boolean z17 = this.x;
                if (!z17) {
                    d26.N(obj);
                    l5g l5gVar2 = (l5g) this.y;
                    uo3 uo3Var2 = new uo3((at9) this.z, (byte) 8);
                    this.x = true;
                    if (l5gVar2.a(uo3Var2, this) == jc3Var15) {
                        return jc3Var15;
                    }
                } else {
                    if (!z17) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                qp3.j();
                return null;
            case 15:
                jc3 jc3Var16 = jc3.q;
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(1000L, this) == jc3Var16) {
                        return jc3Var16;
                    }
                } else {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                df8.e().a(tbk.a, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after 1000 ms");
                ((vsb) this.z).j(new l63(7));
                return woi.a;
            case 16:
                jc3 jc3Var17 = jc3.q;
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ut5 ut5Var = (ut5) this.y;
                k6b k6bVar = (k6b) this.z;
                this.x = true;
                Object objP = ut5Var.p(k6bVar, this);
                return objP != jc3Var17 ? objP : jc3Var17;
            case 17:
                jc3 jc3Var18 = jc3.q;
                boolean z20 = this.x;
                if (z20) {
                    if (z20) {
                        d26.N(obj);
                        return woi.a;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ArrayList arrayListV = tb2.v(obj);
                roe roeVar = ((c3a) this.y).a;
                b83 b83Var = new b83((Object) arrayListV, this.z, (byte) 9);
                this.x = true;
                roe.n(roeVar, b83Var, this);
                return jc3Var18;
            case 18:
                de6 de6Var = (de6) this.z;
                bpc bpcVar = (bpc) this.y;
                jc3 jc3Var19 = jc3.q;
                boolean z21 = this.x;
                if (!z21) {
                    d26.N(obj);
                    c83 c83VarL = bpcVar.h.l(de6Var);
                    b83 b83Var2 = new b83((Object) bpcVar, (Object) de6Var, (byte) 11);
                    this.x = true;
                    if (c83VarL.a(b83Var2, this) == jc3Var19) {
                        return jc3Var19;
                    }
                } else {
                    if (!z21) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 19:
                ex exVar = (ex) this.z;
                hc3 hc3Var = (hc3) this.y;
                jc3 jc3Var20 = jc3.q;
                boolean z22 = this.x;
                if (!z22) {
                    ArrayList arrayListV2 = tb2.v(obj);
                    o1d o1dVar3 = new o1d();
                    j1d j1dVar = new j1d();
                    rg5 rg5VarA = exVar.G.a();
                    ufd ufdVar = new ufd(j1dVar, exVar, arrayListV2, o1dVar3, hc3Var);
                    this.y = null;
                    this.x = true;
                    if (rg5VarA.a(ufdVar, this) == jc3Var20) {
                        return jc3Var20;
                    }
                } else {
                    if (!z22) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 20:
                jc3 jc3Var21 = jc3.q;
                boolean z23 = this.x;
                if (z23) {
                    if (z23) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                tgd tgdVar = (tgd) this.y;
                om3 om3Var = (om3) this.z;
                this.x = true;
                Object objI2 = tgdVar.i(false, om3Var, this);
                return objI2 != jc3Var21 ? objI2 : jc3Var21;
            case 21:
                wxf wxfVar = (wxf) this.y;
                jc3 jc3Var22 = jc3.q;
                boolean z24 = this.x;
                if (!z24) {
                    d26.N(obj);
                    if (wxfVar != null) {
                        zxf zxfVar = (zxf) wxfVar;
                        xxf xxfVarB = zxfVar.b().b();
                        boolean z25 = zxfVar.b().a() != null;
                        t4 t4Var = (t4) this.z;
                        int iOrdinal = xxfVarB.ordinal();
                        long j3 = Long.MAX_VALUE;
                        if (iOrdinal == 0) {
                            j = 4000;
                        } else if (iOrdinal == 1) {
                            j = 10000;
                        } else {
                            if (iOrdinal != 2) {
                                qp3.c();
                                return null;
                            }
                            j = Long.MAX_VALUE;
                        }
                        if (t4Var != null) {
                            AccessibilityManager accessibilityManager = ((ur) t4Var).a;
                            if (j >= 2147483647L) {
                                j3 = j;
                            } else {
                                b = z25 ? (byte) 7 : (byte) 3;
                                if (Build.VERSION.SDK_INT >= 29) {
                                    int iA = tr.a(accessibilityManager, (int) j, b);
                                    if (iA != Integer.MAX_VALUE) {
                                        j3 = iA;
                                    }
                                } else if (!z25 || !accessibilityManager.isTouchExplorationEnabled()) {
                                    j3 = j;
                                }
                            }
                        } else {
                            j3 = j;
                        }
                        this.x = true;
                        if (bf3.p(j3, this) == jc3Var22) {
                            return jc3Var22;
                        }
                    }
                    return woi.a;
                }
                if (!z24) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ((zxf) wxfVar).a();
                return woi.a;
            case 22:
                woi woiVar4 = woi.a;
                jc3 jc3Var23 = jc3.q;
                boolean z26 = this.x;
                if (!z26) {
                    d26.N(obj);
                    SyncWorker syncWorker = (SyncWorker) this.y;
                    rg5 rg5Var = ((wkg) this.z).c;
                    this.x = true;
                    ef8 ef8Var = SyncWorker.i;
                    ba0 ba0Var = new ba0(new ba0(new fh5(rg5Var, null), (byte) 6), b2);
                    g8e g8eVar = new g8e((byte) 7);
                    qz4 qz4Var = leg.f;
                    bki.h(2, g8eVar);
                    Object objA = leg.b0(ba0Var, qz4Var, g8eVar).a(new uo3(syncWorker, b2), this);
                    if (objA != jc3Var23) {
                        objA = woiVar4;
                    }
                    if (objA == jc3Var23) {
                        return jc3Var23;
                    }
                } else {
                    if (!z26) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar4;
            case 23:
                jc3 jc3Var24 = jc3.q;
                boolean z27 = this.x;
                if (z27) {
                    if (z27) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((hc3) this.y).i().R(nfi.t) == null) {
                    ds.r("Expected a TransactionElement in the CoroutineContext but none was found.");
                    return null;
                }
                gt5 gt5Var = (gt5) this.z;
                this.x = true;
                Object objJ = gt5Var.j(this);
                return objJ == jc3Var24 ? jc3Var24 : objJ;
            case 24:
                jc3 jc3Var25 = jc3.q;
                boolean z28 = this.x;
                if (z28) {
                    if (z28) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                pfi pfiVar = (pfi) this.y;
                dji djiVar = (dji) this.z;
                this.x = true;
                Object objA2 = djiVar.a(pfiVar, this);
                return objA2 != jc3Var25 ? objA2 : jc3Var25;
            case 25:
                jc3 jc3Var26 = jc3.q;
                boolean z29 = this.x;
                if (z29) {
                    if (z29) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sgg sggVar = (sgg) this.y;
                eji ejiVar = (eji) this.z;
                this.x = true;
                Object objA3 = ejiVar.a(sggVar, this);
                return objA3 != jc3Var26 ? objA3 : jc3Var26;
            case 26:
                v87 v87Var = (v87) this.z;
                jc3 jc3Var27 = jc3.q;
                boolean z30 = this.x;
                try {
                    if (!z30) {
                        d26.N(obj);
                        dji djiVar2 = (dji) this.y;
                        this.x = true;
                        objC = djiVar2.c(this);
                        if (objC == jc3Var27) {
                            return jc3Var27;
                        }
                    } else {
                        if (!z30) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objC = obj;
                    }
                    v87Var.b();
                    return woi.a;
                } catch (Throwable th3) {
                    v87Var.b();
                    throw th3;
                }
            case 27:
                jc3 jc3Var28 = jc3.q;
                boolean z31 = this.x;
                if (!z31) {
                    d26.N(obj);
                    eji ejiVar2 = (eji) this.y;
                    this.x = true;
                    objF = ejiVar2.f(this);
                    if (objF == jc3Var28) {
                        return jc3Var28;
                    }
                } else {
                    if (!z31) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objF = obj;
                }
                return woi.a;
            default:
                p0d p0dVar = (p0d) this.y;
                View view = (View) this.z;
                jc3 jc3Var29 = jc3.q;
                boolean z32 = this.x;
                try {
                    if (!z32) {
                        d26.N(obj);
                        this.x = true;
                        if (p0dVar.I(this) == jc3Var29) {
                            return jc3Var29;
                        }
                    } else {
                        if (!z32) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    if (ebk.a(view) == p0dVar) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                    return woi.a;
                } catch (Throwable th4) {
                    if (ebk.a(view) == p0dVar) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                    throw th4;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vt(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vt(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
    }
}
