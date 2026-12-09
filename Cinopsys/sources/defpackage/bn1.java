package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class bn1 {
    public static final jy1 f;
    public static final bg2 g;
    public static int i;
    public static final n3 a = new n3(1);
    public static final ev3 b = new ev3(new ya6(23));
    public static final xw2 c = new xw2((byte) 4);
    public static final fm7[] d = new fm7[0];
    public static final xw2 e = new xw2((byte) 25);
    public static final llk h = new llk(1);

    static {
        byte b2 = 26;
        f = new jy1(b2);
        g = new bg2(b2);
    }

    public static final void A(cnd cndVar) {
        ds7 ds7Var = cndVar.h().i;
        if (ds7Var != ds7.t && ds7Var != ds7.u) {
            vbd.o("Failed to enable `SavedStateHandle` for `", cndVar, "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `", ds7Var, "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.");
        } else if (cndVar.f().z("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            xmd xmdVar = new xmd(cndVar.f(), (wzi) cndVar);
            cndVar.f().H("androidx.lifecycle.internal.SavedStateHandlesProvider", xmdVar);
            cndVar.h().a(new a1d(xmdVar, (byte) 2));
        }
    }

    public static final boolean B(long j, long j2) {
        return j == j2;
    }

    public static View C(View view, int i2) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = gt.h1;
            if (declaredMethod == null) {
                declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
                gt.h1 = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            if (e77.i(declaredMethod.invoke(view, null), Integer.valueOf(i2))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewC = C(viewGroup.getChildAt(i3), i2);
                    if (viewC != null) {
                        return viewC;
                    }
                }
            }
        }
        return null;
    }

    public static final void D(long j, byte[] bArr, int i2, int i3, int i4) {
        int i5 = 7 - i3;
        int i6 = 8 - i4;
        if (i6 > i5) {
            return;
        }
        while (true) {
            int i7 = yb6.a[(int) ((j >> (i5 << 3)) & 255)];
            int i8 = i2 + 1;
            bArr[i2] = (byte) (i7 >> 8);
            i2 += 2;
            bArr[i8] = (byte) i7;
            if (i5 == i6) {
                return;
            } else {
                i5--;
            }
        }
    }

    public static u47 E(Collection collection) {
        collection.getClass();
        return new u47(0, collection.size() - 1, 1);
    }

    public static boolean F() {
        try {
            if (gt.c1 == null) {
                gt.c1 = Class.forName("android.os.SystemProperties");
            }
            Method declaredMethod = gt.d1;
            if (declaredMethod == null) {
                Class cls = gt.c1;
                declaredMethod = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                gt.d1 = declaredMethod;
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return e77.i(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static int G(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static final long H(int i2, byte[] bArr) {
        return ((((long) bArr[i2]) & 255) << 56) | ((((long) bArr[i2 + 1]) & 255) << 48) | ((((long) bArr[i2 + 2]) & 255) << 40) | ((((long) bArr[i2 + 3]) & 255) << 32) | ((((long) bArr[i2 + 4]) & 255) << 24) | ((((long) bArr[i2 + 5]) & 255) << 16) | ((((long) bArr[i2 + 6]) & 255) << 8) | (((long) bArr[i2 + 7]) & 255);
    }

    public static final ymd I(wzi wziVar) {
        wmd wmdVar = new wmd();
        vg3 vg3VarI = v76.I(wziVar);
        vg3VarI.getClass();
        uzi uziVarE = wziVar.e();
        uziVarE.getClass();
        return (ymd) new gy0(uziVarE, wmdVar, vg3VarI).x(r1d.a(ymd.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static File J(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, bjb.C(i2, str));
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static void L(qj0 qj0Var) {
        if (qj0.i == null) {
            qj0.i = new qj0();
            pj0 pj0Var = new pj0("Okio Watchdog");
            pj0Var.setDaemon(true);
            pj0Var.start();
        }
        long jNanoTime = System.nanoTime();
        long j = qj0Var.c;
        boolean z = qj0Var.a;
        if (j != 0) {
            if (z) {
                qj0Var.g = Math.min(j, qj0Var.c() - jNanoTime) + jNanoTime;
            } else {
                qj0Var.g = jNanoTime + j;
            }
        } else {
            if (!z) {
                throw new AssertionError();
            }
            qj0Var.g = qj0Var.c();
        }
        xv2 xv2Var = qj0.h;
        int i2 = xv2Var.t + 1;
        xv2Var.t = i2;
        qj0[] qj0VarArr = (qj0[]) xv2Var.u;
        if (i2 == qj0VarArr.length) {
            qj0[] qj0VarArr2 = new qj0[i2 << 1];
            ze0.D0(0, 0, 14, qj0VarArr, qj0VarArr2);
            xv2Var.u = qj0VarArr2;
        }
        xv2Var.g(i2, qj0Var);
        if (qj0Var.f == 1) {
            qj0.k.signal();
        }
    }

    public static final boolean M(up3 up3Var, int i2, int i3) {
        up3Var.getClass();
        if (i2 <= i3 || !up3Var.k) {
            return up3Var.j && !up3Var.l.contains(Integer.valueOf(i2));
        }
        return false;
    }

    public static List N(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static List O(Object... objArr) {
        objArr.getClass();
        if (objArr.length <= 0) {
            return mp4.q;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static List P(Object obj) {
        return obj != null ? N(obj) : mp4.q;
    }

    public static MappedByteBuffer Q(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static ArrayList R(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new he0(objArr, true));
    }

    public static final List S(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : N(list.get(0));
        }
        return mp4.q;
    }

    public static final void T(int i2, int i3) {
        if (i3 < 0) {
            ds.i(tb2.k(i3, "fromIndex (0) is greater than toIndex (", ")."));
        } else {
            if (i3 <= i2) {
                return;
            }
            ds.l(cg5.j(i3, i2, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static final e03 U(ds7 ds7Var, uu5 uu5Var) {
        Object obj = (ns7) uu5Var.k(ua8.a);
        boolean zG = uu5Var.g(obj);
        Object objT = uu5Var.T();
        Object obj2 = a13.a;
        if (zG || objT == obj2) {
            objT = new e03();
            uu5Var.t0(objT);
        }
        e03 e03Var = (e03) objT;
        boolean zI = uu5Var.i(e03Var) | uu5Var.i(obj);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj2) {
            objT2 = new i2b(obj, e03Var, (byte) 5);
            uu5Var.t0(objT2);
        }
        jn4.d(e03Var, obj, (gt5) objT2, uu5Var);
        boolean zI2 = uu5Var.i(e03Var) | uu5Var.e(ds7Var.ordinal());
        Object objT3 = uu5Var.T();
        if (zI2 || objT3 == obj2) {
            objT3 = new vi((byte) 14, null, e03Var, ds7Var);
            uu5Var.t0(objT3);
        }
        jn4.i(e03Var, ds7Var, (ut5) objT3, uu5Var);
        return e03Var;
    }

    public static final void V(Object[] objArr, int i2, int i3) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object W(et5 et5Var, ut5 ut5Var, la3 la3Var) {
        vq vqVar;
        if (la3Var instanceof vq) {
            vqVar = (vq) la3Var;
            int i2 = vqVar.w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vqVar.w = i2 - Integer.MIN_VALUE;
            } else {
                vqVar = new vq(la3Var);
            }
        } else {
            vqVar = new vq(la3Var);
        }
        Object obj = vqVar.v;
        int i3 = vqVar.w;
        ja3 ja3Var = null;
        try {
            if (i3 == 0) {
                d26.N(obj);
                c0 c0Var = new c0((byte) 2, ja3Var, et5Var, ut5Var);
                vqVar.w = 1;
                Object objQ = bv3.q(vqVar, c0Var);
                jc3 jc3Var = jc3.q;
                if (objQ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (mq unused) {
        }
        return woi.a;
    }

    public static Object X(ut5 ut5Var) {
        return bf3.b0(ip4.q, ut5Var);
    }

    public static final fwi Y() {
        byte[] bArr = new byte[16];
        a1e.a.nextBytes(bArr);
        byte b2 = (byte) (bArr[6] & 15);
        bArr[6] = b2;
        bArr[6] = (byte) (b2 | 64);
        byte b3 = (byte) (bArr[8] & 63);
        bArr[8] = b3;
        bArr[8] = (byte) (b3 | 128);
        return s06.R(bArr);
    }

    public static final String Z(Object[] objArr, int i2, int i3, r2 r2Var) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == r2Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final void a(sr9 sr9Var, gt5 gt5Var, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(-932836462);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            ayc.k(uu5Var, bv3.r(sr9Var, gt5Var));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qy1(b2, i2, gt5Var, sr9Var);
        }
    }

    public static void a0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static final f17 b(id7 id7Var, String str) {
        return new f17(str, new g17(id7Var));
    }

    public static void b0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static sr9 c(sr9 sr9Var, jr jrVar, dsa dsaVar, boolean z, qm1 qm1Var) {
        return sr9Var.K(new oq(jrVar, dsaVar, z, qm1Var));
    }

    public static String c0(long j) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        return Float.intBitsToFloat(i2) == Float.intBitsToFloat(i3) ? lra.p("CornerRadius.circular(", as4.f0(Float.intBitsToFloat(i2)), ")") : bjb.q("CornerRadius.elliptical(", as4.f0(Float.intBitsToFloat(i2)), ", ", as4.f0(Float.intBitsToFloat(i3)), ")");
    }

    public static final Object d(jr jrVar, float f2, ir irVar, qw3 qw3Var, Object obj, id5 id5Var, ojg ojgVar) {
        Object objP;
        float f3 = qw3Var.f(obj);
        float fH = Float.isNaN(jrVar.j.h()) ? 0.0f : jrVar.j.h();
        return (Float.isNaN(f3) || fH == f3 || (objP = v76.p(fH, f3, f2, id5Var, new f6(irVar, (byte) 3), ojgVar)) != jc3.q) ? woi.a : objP;
    }

    public static final void d0(int i2, String str, String str2) {
        StringBuilder sbN = b3.n("Expected ", i2, str2, " at index ", ", but was '");
        sbN.append(str.charAt(i2));
        sbN.append('\'');
        throw new IllegalArgumentException(sbN.toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(jr jrVar, Object obj, float f2, tji tjiVar, ev3 ev3Var, la3 la3Var) {
        sq sqVar;
        float f3;
        l1d l1dVar;
        if (la3Var instanceof sq) {
            sqVar = (sq) la3Var;
            int i2 = sqVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sqVar.y = i2 - Integer.MIN_VALUE;
            } else {
                sqVar = new sq(la3Var);
            }
        } else {
            sqVar = new sq(la3Var);
        }
        Object obj2 = sqVar.x;
        int i3 = sqVar.y;
        if (i3 == 0) {
            d26.N(obj2);
            l1d l1dVar2 = new l1d();
            l1dVar2.q = f2;
            wt5 uqVar = new uq(jrVar, f2, tjiVar, l1dVar2, ev3Var, null);
            sqVar.v = l1dVar2;
            sqVar.w = f2;
            sqVar.y = 1;
            Object objA = jrVar.a(obj, k4a.q, uqVar, sqVar);
            Object obj3 = jc3.q;
            if (objA == obj3) {
                return obj3;
            }
            f3 = f2;
            l1dVar = l1dVar2;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f3 = sqVar.w;
            l1dVar = sqVar.v;
            d26.N(obj2);
        }
        return new Float(f3 - l1dVar.q);
    }

    public static void e0(Parcel parcel, int i2, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        parcel.writeBundle(bundle);
        s0(parcel, iR0);
    }

    public static Object f(jr jrVar, Object obj, float f2, zq zqVar) {
        tji tjiVarB;
        ev3 ev3VarA;
        if (jrVar.d()) {
            tjiVarB = jrVar.d;
            if (tjiVarB == null) {
                e77.X("snapAnimationSpec");
                throw null;
            }
        } else {
            tjiVarB = nq.b();
        }
        tji tjiVar = tjiVarB;
        if (jrVar.d()) {
            ev3VarA = jrVar.e;
            if (ev3VarA == null) {
                e77.X("decayAnimationSpec");
                throw null;
            }
        } else {
            ev3VarA = nq.a();
        }
        return e(jrVar, obj, f2, tjiVar, ev3VarA, zqVar);
    }

    public static void f0(Parcel parcel, int i2, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        parcel.writeByteArray(bArr);
        s0(parcel, iR0);
    }

    public static final void g(ucg ucgVar, ucg ucgVar2) {
        for (Map.Entry entry : ucgVar2.a()) {
            ucgVar.f((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public static void g0(Parcel parcel, int i2, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        s0(parcel, iR0);
    }

    public static ArrayList h(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new he0(objArr, true));
    }

    public static void h0(Parcel parcel, int i2, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        parcel.writeStrongBinder(iBinder);
        s0(parcel, iR0);
    }

    public static qj0 i() throws InterruptedException {
        xv2 xv2Var = qj0.h;
        qj0 qj0Var = ((qj0[]) xv2Var.u)[1];
        if (qj0Var == null) {
            long jNanoTime = System.nanoTime();
            qj0.k.await(qj0.l, TimeUnit.MILLISECONDS);
            if (((qj0[]) xv2Var.u)[1] != null || System.nanoTime() - jNanoTime < qj0.m) {
                return null;
            }
            return qj0.i;
        }
        long jNanoTime2 = qj0Var.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            qj0.k.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        xv2Var.l(qj0Var);
        qj0Var.e = (byte) 2;
        return qj0Var;
    }

    public static void i0(Parcel parcel, int i2, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        parcel.writeIntArray(iArr);
        s0(parcel, iR0);
    }

    public static int j(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        arrayList.getClass();
        T(arrayList.size(), size);
        int i2 = size - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            int iZ = v76.z((Comparable) arrayList.get(i4), comparable);
            if (iZ < 0) {
                i3 = i4 + 1;
            } else {
                if (iZ <= 0) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static void j0(Parcel parcel, int i2, Parcelable parcelable, int i3) {
        if (parcelable == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        parcelable.writeToParcel(parcel, i3);
        s0(parcel, iR0);
    }

    public static void k0(Parcel parcel, int i2, String str) {
        if (str == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        parcel.writeString(str);
        s0(parcel, iR0);
    }

    public static final pyc l(ssf ssfVar) {
        ssfVar.getClass();
        return new pyc(ssfVar);
    }

    public static void l0(Parcel parcel, int i2, List list) {
        if (list == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        parcel.writeStringList(list);
        s0(parcel, iR0);
    }

    public static final qyc m(l1g l1gVar) {
        l1gVar.getClass();
        return new qyc(l1gVar);
    }

    public static void m0(Parcel parcel, int i2, Parcelable[] parcelableArr, int i3) {
        if (parcelableArr == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i3);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        s0(parcel, iR0);
    }

    public static pw7 n(pw7 pw7Var) {
        pw7Var.getClass();
        pw7Var.o();
        pw7Var.u = true;
        return pw7Var.t > 0 ? pw7Var : pw7.v;
    }

    public static void n0(Parcel parcel, int i2, List list) {
        if (list == null) {
            return;
        }
        int iR0 = r0(parcel, i2);
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            Parcelable parcelable = (Parcelable) list.get(i3);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        s0(parcel, iR0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable o(rg5 rg5Var, sg5 sg5Var, la3 la3Var) throws Throwable {
        mh5 mh5Var;
        o1d o1dVar;
        CancellationException cancellationExceptionZ;
        if (la3Var instanceof mh5) {
            mh5Var = (mh5) la3Var;
            int i2 = mh5Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mh5Var.x = i2 - Integer.MIN_VALUE;
            } else {
                mh5Var = new mh5(la3Var);
            }
        } else {
            mh5Var = new mh5(la3Var);
        }
        Object obj = mh5Var.w;
        int i3 = mh5Var.x;
        byte b2 = 1;
        if (i3 == 0) {
            d26.N(obj);
            o1d o1dVar2 = new o1d();
            try {
                sg5 b83Var = new b83(sg5Var, o1dVar2, b2);
                mh5Var.v = o1dVar2;
                mh5Var.x = 1;
                Object objA = rg5Var.a(b83Var, mh5Var);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                o1dVar = o1dVar2;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o1dVar = mh5Var.v;
            try {
                d26.N(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) o1dVar.q;
        if (th3 == null || !th3.equals(th)) {
            yb3 yb3Var = mh5Var.t;
            yb3Var.getClass();
            u97 u97Var = (u97) yb3Var.R(akd.H);
            if (u97Var == null || !u97Var.isCancelled() || (cancellationExceptionZ = u97Var.z()) == null || !cancellationExceptionZ.equals(th)) {
                if (th3 == null) {
                    return th;
                }
                if (th instanceof CancellationException) {
                    gq4.G(th3, th);
                    throw th3;
                }
                gq4.G(th, th3);
                throw th;
            }
        }
        throw th;
    }

    public static final sr9 o0(sr9 sr9Var, float f2) {
        return sr9Var.K(new bhk(f2));
    }

    public static void p(String str, Object obj) {
        if (obj != null) {
            return;
        }
        vbd.s(str);
    }

    public static mlk p0(Set set) {
        mlk mlkVar = new mlk();
        mlkVar.c = h;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            rkk rkkVar = (rkk) it.next();
            jn4.j0("key", rkkVar);
            boolean z = rkkVar.c;
            HashMap map = mlkVar.b;
            HashMap map2 = mlkVar.a;
            if (!z) {
                map.remove(rkkVar);
                map2.put(rkkVar, mlk.d);
            } else {
                if (!z) {
                    ds.i("key must be repeating");
                    return null;
                }
                map2.remove(rkkVar);
                map.put(rkkVar, mlk.e);
            }
        }
        return mlkVar;
    }

    public static final void q(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            ds.g(i2 != i3 ? cg5.j(i2, i3, "Both size ", " and step ", " must be greater than zero.") : tb2.k(i2, "size ", " must be greater than zero."));
        }
    }

    public static void q0(Parcel parcel, int i2, int i3) {
        parcel.writeInt((i3 << 16) | i2);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x008b A[RETURN] */
    public static final Object r(qw3 qw3Var, float f2, float f3, gt5 gt5Var, et5 et5Var) {
        if (Float.isNaN(f2)) {
            ds.i("The offset provided to computeTarget must not be NaN.");
            return null;
        }
        boolean z = Math.abs(f3) > 0.0f;
        boolean z2 = z && f3 > 0.0f;
        if (!z) {
            Object objA = qw3Var.a(f2);
            objA.getClass();
            return objA;
        }
        if (Math.abs(f3) >= Math.abs(((Number) et5Var.b()).floatValue())) {
            Object objB = qw3Var.b(f2, z2);
            objB.getClass();
            return objB;
        }
        Object objB2 = qw3Var.b(f2, false);
        objB2.getClass();
        float f4 = qw3Var.f(objB2);
        Object objB3 = qw3Var.b(f2, true);
        objB3.getClass();
        float f5 = qw3Var.f(objB3);
        float fAbs = Math.abs(((Number) gt5Var.j(Float.valueOf(Math.abs(f4 - f5)))).floatValue());
        if (!z2) {
            f4 = f5;
        }
        boolean z3 = Math.abs(f4 - f2) >= fAbs;
        if (z3) {
            if (z2) {
                return objB3;
            }
            return objB2;
        }
        if (z3) {
            qp3.c();
            return null;
        }
        if (z2) {
            return objB2;
        }
        return objB3;
    }

    public static int r0(Parcel parcel, int i2) {
        parcel.writeInt(i2 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static boolean s(File file, Resources resources, int i2) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i2);
            try {
                boolean zT = t(file, inputStreamOpenRawResource);
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused) {
                    }
                }
                return zT;
            } catch (Throwable th) {
                th = th;
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    public static void s0(Parcel parcel, int i2) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i2 - 4);
        parcel.writeInt(iDataPosition - i2);
        parcel.setDataPosition(iDataPosition);
    }

    public static boolean t(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 != -1) {
                            fileOutputStream2.write(bArr, 0, i2);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileOutputStream2.close();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static qn5 u(Context context) {
        ProviderInfo providerInfo;
        on5 on5Var;
        ApplicationInfo applicationInfo;
        byte b2 = 22;
        ae0 rw3Var = Build.VERSION.SDK_INT >= 28 ? new rw3(b2) : new ae0(b2);
        PackageManager packageManager = context.getPackageManager();
        p("Package manager required to locate emoji font provider", packageManager);
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            on5Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrJ = rw3Var.j(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrJ) {
                    arrayList.add(signature.toByteArray());
                }
                on5Var = new on5(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                on5Var = null;
            }
        }
        if (on5Var != null) {
            return new qn5(new pn5(context, on5Var));
        }
        return null;
    }

    public static Handler v(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return n50.c(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e2) {
            e = e2;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e5) {
            Throwable cause = e5.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            w46.n(cause);
            return null;
        }
    }

    public static pw7 w() {
        return new pw7(10);
    }

    public static final tmd y(x2a x2aVar) {
        tmd tmdVar;
        LinkedHashMap linkedHashMap = x2aVar.a;
        cnd cndVar = (cnd) linkedHashMap.get(e);
        Bundle bundle = null;
        if (cndVar == null) {
            ds.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        wzi wziVar = (wzi) linkedHashMap.get(f);
        if (wziVar == null) {
            ds.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) linkedHashMap.get(g);
        String str = (String) linkedHashMap.get(zsk.g);
        if (str == null) {
            ds.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        and andVarZ = cndVar.f().z("androidx.lifecycle.internal.SavedStateHandlesProvider");
        xmd xmdVar = andVarZ instanceof xmd ? (xmd) andVarZ : null;
        if (xmdVar == null) {
            ds.r("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = I(wziVar).b;
        tmd tmdVar2 = (tmd) linkedHashMap2.get(str);
        if (tmdVar2 != null) {
            return tmdVar2;
        }
        xmdVar.b();
        Bundle bundle3 = xmdVar.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                xmdVar.c = null;
            }
            bundle = bundle4;
        }
        if (bundle != null) {
            bundle2 = bundle;
        }
        if (bundle2 == null) {
            tmdVar = new tmd();
        } else {
            ClassLoader classLoader = tmd.class.getClassLoader();
            classLoader.getClass();
            bundle2.setClassLoader(classLoader);
            zi8 zi8Var = new zi8(bundle2.size());
            for (String str2 : bundle2.keySet()) {
                str2.getClass();
                zi8Var.put(str2, bundle2.get(str2));
            }
            tmdVar = new tmd(zi8Var.b());
        }
        linkedHashMap2.put(str, tmdVar);
        return tmdVar;
    }

    public static final long z() {
        return Thread.currentThread().getId();
    }

    public final void K(bjd bjdVar, Object obj) {
        bjdVar.getClass();
        if (obj == null) {
            return;
        }
        jjd jjdVarF0 = bjdVar.f0(x());
        try {
            k(jjdVarF0, obj);
            jjdVarF0.Z();
            bv3.l(jjdVarF0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public abstract void k(jjd jjdVar, Object obj);

    public abstract String x();
}
