package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class qgl implements aq4 {
    public static final Object a = new Object();
    public static final xw b = new xw(6);
    public static final pa7 c = new pa7(2);
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static void A(int i, int i2, int i3) {
        String strK;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strK = k(i, i3, "start index");
            } else {
                strK = (i2 < 0 || i2 > i3) ? k(i2, i3, "end index") : i53.C("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strK);
        }
    }

    public static void B(String str, boolean z) {
        if (z) {
            return;
        }
        ds.r(str);
    }

    public static void C(boolean z) {
        if (z) {
            return;
        }
        w46.q();
    }

    public static final int D(jjd jjdVar, String str) {
        jjdVar.getClass();
        int columnCount = jjdVar.getColumnCount();
        int i = 0;
        while (true) {
            if (i >= columnCount) {
                i = -1;
                break;
            }
            if (str.equals(jjdVar.getColumnName(i))) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return i;
        }
        String strH = bjb.h('`', "`", str);
        int columnCount2 = jjdVar.getColumnCount();
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount2) {
                i2 = -1;
                break;
            }
            if (strH.equals(jjdVar.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount3 = jjdVar.getColumnCount();
            String strConcat = ".".concat(str);
            String strH2 = bjb.h('`', ".", str);
            for (int i3 = 0; i3 < columnCount3; i3++) {
                String columnName = jjdVar.getColumnName(i3);
                if (columnName.length() >= str.length() + 2 && (edg.w0(columnName, strConcat, false) || (columnName.charAt(0) == '`' && edg.w0(columnName, strH2, false)))) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public static final float E(long j, long j2) {
        return Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static final void F(int i, int i2) {
        if (i <= i2) {
            return;
        }
        ds.l(cg5.j(i, i2, "toIndex (", ") is greater than size (", ")."));
    }

    public static pzi H(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (pzi) objNewInstance;
            } catch (IllegalAccessException e) {
                vbd.p("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                vbd.p("Cannot create an instance of ", cls, e2);
                return null;
            }
        } catch (NoSuchMethodException e3) {
            vbd.p("Cannot create an instance of ", cls, e3);
            return null;
        }
    }

    public static ev3 I() {
        return new ev3(new hb());
    }

    public static final rg5 K(rg5 rg5Var, yb3 yb3Var) {
        if (yb3Var.R(akd.H) != null) {
            vbd.w("Flow context cannot contain job in it. Had ", yb3Var);
            return null;
        }
        if (yb3Var.equals(ip4.q)) {
            return rg5Var;
        }
        return rg5Var instanceof gu5 ? gu5.c((gu5) rg5Var, yb3Var, 0, null, 6) : new b42(rg5Var, yb3Var, 0, null, 12);
    }

    public static final byte[] L(eaa eaaVar) throws IOException {
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequest = eaaVar.a;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] iArrL = pyk.l(networkRequest);
                int[] iArrK = pyk.k(networkRequest);
                objectOutputStream.writeInt(iArrL.length);
                for (int i : iArrL) {
                    objectOutputStream.writeInt(i);
                }
                objectOutputStream.writeInt(iArrK.length);
                for (int i2 : iArrK) {
                    objectOutputStream.writeInt(i2);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    nal.g(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                nal.g(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public static final fy1 M(ja3 ja3Var) {
        Unsafe unsafe;
        fy1 fy1Var;
        fy1 fy1Var2;
        if (!(ja3Var instanceof nc4)) {
            return new fy1(1, ja3Var);
        }
        nc4 nc4Var = (nc4) ja3Var;
        long j = nc4.z;
        loop0: while (true) {
            unsafe = gf0.a;
            Object objectVolatile = unsafe.getObjectVolatile(nc4Var, j);
            fy1Var = null;
            mu5 mu5Var = oc4.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(nc4Var, j, mu5Var);
                fy1Var2 = null;
                break;
            }
            if (objectVolatile instanceof fy1) {
                do {
                    unsafe = gf0.a;
                    if (unsafe.compareAndSwapObject(nc4Var, nc4.z, objectVolatile, mu5Var)) {
                        fy1Var2 = (fy1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(nc4Var, j) == objectVolatile);
            } else if (objectVolatile != mu5Var && !(objectVolatile instanceof Throwable)) {
                qp3.i("Inconsistent state ", objectVolatile);
                return null;
            }
        }
        if (fy1Var2 != null) {
            long j2 = fy1.z;
            Object objectVolatile2 = unsafe.getObjectVolatile(fy1Var2, j2);
            if (!(objectVolatile2 instanceof tv2) || ((tv2) objectVolatile2).d == null) {
                unsafe.putIntVolatile(fy1Var2, fy1.x, 536870911);
                unsafe.putObjectVolatile(fy1Var2, j2, ye.q);
                fy1Var = fy1Var2;
            } else {
                fy1Var2.p();
            }
            if (fy1Var != null) {
                return fy1Var;
            }
        }
        return new fy1(2, ja3Var);
    }

    public static final sr9 N(sr9 sr9Var, boolean z, uu5 uu5Var) {
        sr9Var.getClass();
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = tb2.h(uu5Var);
        }
        c3a c3aVar = (c3a) objT;
        byte b2 = 0;
        c30 c30VarB0 = b0(c3aVar, z ? 1.05f : 1.0f, uu5Var, 6, 0);
        boolean zG = uu5Var.g(c30VarB0);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj) {
            objT2 = new wm1(c30VarB0, b2);
            uu5Var.t0(objT2);
        }
        sr9 sr9VarZ = ick.Z(sr9Var, (gt5) objT2);
        Object objT3 = uu5Var.T();
        if (objT3 == obj) {
            objT3 = new uu(c3aVar, (byte) 1);
            uu5Var.t0(objT3);
        }
        return rjg.b(sr9VarZ, c3aVar, (PointerInputEventHandler) objT3);
    }

    public static final k31 O(int i) {
        if (i == 0) {
            return k31.q;
        }
        if (i == 1) {
            return k31.t;
        }
        ds.i(tb2.k(i, "Could not convert ", " to BackoffPolicy"));
        return null;
    }

    public static final taa P(int i) {
        if (i == 0) {
            return taa.q;
        }
        if (i == 1) {
            return taa.t;
        }
        if (i == 2) {
            return taa.u;
        }
        if (i == 3) {
            return taa.v;
        }
        if (i == 4) {
            return taa.w;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return taa.x;
        }
        ds.i(tb2.k(i, "Could not convert ", " to NetworkType"));
        return null;
    }

    public static final hua Q(int i) {
        if (i == 0) {
            return hua.q;
        }
        if (i == 1) {
            return hua.t;
        }
        ds.i(tb2.k(i, "Could not convert ", " to OutOfQuotaPolicy"));
        return null;
    }

    public static final dck R(int i) {
        if (i == 0) {
            return dck.q;
        }
        if (i == 1) {
            return dck.t;
        }
        if (i == 2) {
            return dck.u;
        }
        if (i == 3) {
            return dck.v;
        }
        if (i == 4) {
            return dck.w;
        }
        if (i == 5) {
            return dck.x;
        }
        ds.i(tb2.k(i, "Could not convert ", " to State"));
        return null;
    }

    public static final void S(zi8 zi8Var, String str, reb rebVar) {
        reb rebVar2 = (reb) zi8Var.get(str);
        if (rebVar2 != null) {
            rebVar = rebVar2.a(rebVar);
        }
        zi8Var.put(str, rebVar);
    }

    public static final boolean T(uu5 uu5Var) {
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = jn4.B(uu5Var);
            uu5Var.t0(objT);
        }
        zs9 zs9Var = (zs9) ((hc3) objT).i().R(xe8.S);
        return e77.h(zs9Var != null ? Float.valueOf(zs9Var.G()) : null, 0.0f);
    }

    public static final int U(taa taaVar) {
        int iOrdinal = taaVar.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3) {
                    i = 4;
                    if (iOrdinal != 4) {
                        if (Build.VERSION.SDK_INT >= 30 && taaVar == taa.x) {
                            return 5;
                        }
                        ds.h(taaVar, " to int", "Could not convert ");
                        return 0;
                    }
                }
            }
        }
        return i;
    }

    public static final String V(int i) {
        return bjb.C(i, "tmdb:");
    }

    public static final long W(dh7 dh7Var, r96 r96Var) {
        dh7Var.getClass();
        r96Var.getClass();
        int iOrdinal = r96Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                try {
                    return dh7Var.F(0L);
                } catch (Exception unused) {
                    return 9205357640488583168L;
                }
            }
            if (iOrdinal != 2) {
                qp3.c();
                return 0L;
            }
        }
        return dh7Var.Y(0L);
    }

    public static final zm1 X(tm1 tm1Var, uu5 uu5Var, int i) {
        if ((i & 1) != 0) {
            tm1Var = new tm1(15, 0.0f);
        }
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = new ym1(tm1Var);
            uu5Var.t0(objT);
        }
        ym1 ym1Var = (ym1) objT;
        ja3 ja3Var = null;
        zz zzVarB = b00.b((!ym1Var.a() || T(uu5Var)) ? 1.0f : tm1Var.a(), ayc.e0(0.5f, 1500.0f, null, 4), "bounceScale", null, uu5Var, 3072, 20);
        Boolean boolValueOf = Boolean.valueOf(ym1Var.a());
        boolean zG = uu5Var.g(tm1Var);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == jy1Var) {
            objT2 = new a0((byte) 12, ja3Var, (Object) ym1Var, (Object) tm1Var);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, boolValueOf);
        return new zm1(ym1Var, ((Number) zzVarB.getValue()).floatValue());
    }

    public static final zz Y(Object obj, tm1 tm1Var, uu5 uu5Var, int i) {
        Object obj2;
        tm1 tm1Var2;
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(Boolean.TRUE);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        Object objT2 = uu5Var.T();
        if (objT2 == jy1Var) {
            objT2 = tl8.B(obj);
            uu5Var.t0(objT2);
        }
        e4a e4aVar2 = (e4a) objT2;
        Object objT3 = uu5Var.T();
        if (objT3 == jy1Var) {
            objT3 = tl8.B(Boolean.FALSE);
            uu5Var.t0(objT3);
        }
        e4a e4aVar3 = (e4a) objT3;
        boolean zT = T(uu5Var);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && uu5Var.i(obj)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !uu5Var.g(tm1Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objT4 = uu5Var.T();
        if (z3 || objT4 == jy1Var) {
            obj2 = obj;
            tm1Var2 = tm1Var;
            ha haVar = new ha(obj2, tm1Var2, e4aVar, e4aVar2, e4aVar3, null, (byte) 4);
            uu5Var.t0(haVar);
            objT4 = haVar;
        } else {
            obj2 = obj;
            tm1Var2 = tm1Var;
        }
        jn4.h((ut5) objT4, uu5Var, obj2);
        return b00.b((!((Boolean) e4aVar3.getValue()).booleanValue() || zT) ? 1.0f : tm1Var2.a(), ayc.e0(0.5f, 1500.0f, null, 4), "bounceOnChangeScale", null, uu5Var, 3072, 20);
    }

    public static final et5 Z(final int i, final et5 et5Var, uu5 uu5Var, int i2) {
        et5Var.getClass();
        final l76 l76Var = (l76) uu5Var.k(x13.h);
        boolean zI = uu5Var.i(l76Var) | ((((i2 & 14) ^ 6) > 4 && uu5Var.e(i)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && uu5Var.g(et5Var)) || (i2 & 48) == 32);
        Object objT = uu5Var.T();
        if (zI || objT == a13.a) {
            objT = new et5() { // from class: um1
                @Override // defpackage.et5
                public final Object b() {
                    l76Var.a(i);
                    et5Var.b();
                    return woi.a;
                }
            };
            uu5Var.t0(objT);
        }
        return (et5) objT;
    }

    public static final void a(Object obj, String str, sr9 sr9Var, u73 u73Var, uu5 uu5Var, int i, int i2) {
        int i3 = i << 3;
        int i4 = (i & 126) | (i3 & 7168) | (i3 & 57344) | (i3 & 458752) | (i3 & 3670016) | (i3 & 29360128) | (i3 & 234881024) | (i3 & 1879048192);
        int i5 = i4 >> 3;
        s06.a(new nj0(obj, (bj0) uu5Var.k(s88.a), nsf.a((Context) uu5Var.k(st.b))), str, sr9Var, jj0.M, null, xe8.y, (i2 & 64) != 0 ? s73.b : u73Var, true, uu5Var, (i4 & 112) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (3670016 & i5) | (29360128 & i5) | (i5 & 234881024) | ((((i >> 27) & 14) << 27) & 1879048192), 0);
    }

    public static final ti8 a0(nal nalVar, gt5 gt5Var, uu5 uu5Var) {
        Object ahVar;
        nal nalVar2;
        Object obj;
        tl8.N(nalVar, uu5Var);
        Object objN = tl8.N(gt5Var, uu5Var);
        Object[] objArr = new Object[0];
        Object objT = uu5Var.T();
        Object obj2 = a13.a;
        if (objT == obj2) {
            objT = new wg((byte) 1);
            uu5Var.t0(objT);
        }
        Object obj3 = (String) bf3.W(objArr, (et5) objT, uu5Var, 48);
        dh dhVar = (dh) uu5Var.k(p88.a);
        if (dhVar == null) {
            uu5Var.i0(1213380307);
            Object baseContext = (Context) uu5Var.k(st.b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof dh) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            dhVar = (dh) baseContext;
        } else {
            uu5Var.i0(1213379439);
        }
        uu5Var.r(false);
        if (dhVar == null) {
            ds.r("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        Object objD = dhVar.d();
        Object objT2 = uu5Var.T();
        if (objT2 == obj2) {
            objT2 = new ug();
            uu5Var.t0(objT2);
        }
        ug ugVar = (ug) objT2;
        Object objT3 = uu5Var.T();
        if (objT3 == obj2) {
            objT3 = new ti8(ugVar);
            uu5Var.t0(objT3);
        }
        ti8 ti8Var = (ti8) objT3;
        boolean zI = uu5Var.i(ugVar) | uu5Var.i(objD) | uu5Var.g(obj3) | uu5Var.i(nalVar) | uu5Var.g(objN);
        Object objT4 = uu5Var.T();
        if (zI || objT4 == obj2) {
            nalVar2 = nalVar;
            obj = objD;
            ahVar = new ah((Object) ugVar, obj, obj3, (Object) nalVar2, objN, (byte) 0);
            uu5Var.t0(ahVar);
        } else {
            obj = objD;
            ahVar = objT4;
            nalVar2 = nalVar;
        }
        jn4.e(obj, obj3, nalVar2, (gt5) ahVar, uu5Var);
        return ti8Var;
    }

    public static final void b(Object obj, String str, sr9 sr9Var, gt5 gt5Var, gt5 gt5Var2, u73 u73Var, uu5 uu5Var, int i, int i2, int i3) {
        rg1 rg1Var = xe8.v;
        gt5 gt5Var3 = (i3 & 128) != 0 ? null : gt5Var;
        gt5 gt5Var4 = (i3 & 256) != 0 ? null : gt5Var2;
        if ((i3 & 512) != 0) {
            rg1Var = xe8.y;
        }
        rg1 rg1Var2 = rg1Var;
        byte b2 = 1;
        boolean z = (i3 & 16384) != 0;
        int i4 = i << 3;
        int i5 = (i & 126) | (i4 & 7168) | 32768 | (57344 & i4) | 262144 | (i4 & 458752) | 2097152 | (3670016 & i4) | (29360128 & i4) | (234881024 & i4) | (i4 & 1879048192);
        int i6 = ((i >> 27) & 14) | 48 | ((i2 << 3) & 458752);
        int i7 = i5 >> 3;
        nj0 nj0Var = new nj0(obj, (bj0) uu5Var.k(s88.a), nsf.a((Context) uu5Var.k(st.b)));
        int i8 = awi.b;
        s06.a(nj0Var, str, sr9Var, jj0.M, (gt5Var3 == null && gt5Var4 == null) ? null : new wrf(gt5Var3, gt5Var4, b2), rg1Var2, u73Var, z, uu5Var, (i5 & 112) | (i7 & 896) | ((i6 << 15) & 458752) | 1572864, (i6 >> 15) & 14);
    }

    public static final c30 b0(c3a c3aVar, float f, uu5 uu5Var, int i, int i2) {
        c3a c3aVar2;
        c3aVar.getClass();
        if ((i2 & 2) != 0) {
            f = 0.96f;
        }
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = bf3.a(1.0f);
            uu5Var.t0(objT);
        }
        yz yzVar = (yz) objT;
        Object objN = tl8.N(Float.valueOf(f), uu5Var);
        boolean zI = uu5Var.i(yzVar) | uu5Var.g(objN);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj) {
            c3aVar2 = c3aVar;
            Object oy0Var = new oy0((Object) c3aVar2, (Object) yzVar, objN, (ja3) null, (byte) 1);
            uu5Var.t0(oy0Var);
            objT2 = oy0Var;
        } else {
            c3aVar2 = c3aVar;
        }
        jn4.h((ut5) objT2, uu5Var, c3aVar2);
        return yzVar.d;
    }

    public static final void c(Boolean bool, wu0 wu0Var, ns7 ns7Var, gt5 gt5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(696924721);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(bool) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(wu0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                ns7Var = (ns7) uu5Var.k(ua8.a);
            } else {
                uu5Var.b0();
            }
            int i3 = i2 & (-897);
            uu5Var.s();
            boolean zG = uu5Var.g(bool) | uu5Var.g(wu0Var) | uu5Var.g(ns7Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new xs7(ns7Var.h());
                uu5Var.t0(objT);
            }
            d(ns7Var, (xs7) objT, gt5Var, uu5Var, (i3 >> 3) & 896);
        } else {
            uu5Var.b0();
        }
        ns7 ns7Var2 = ns7Var;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nv3((byte) 1, i, bool, wu0Var, ns7Var2, gt5Var);
        }
    }

    public static final float c0(e4a e4aVar) {
        return ((Number) e4aVar.getValue()).floatValue();
    }

    public static final void d(ns7 ns7Var, xs7 xs7Var, gt5 gt5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(228371534);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(ns7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(xs7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean zI = uu5Var.i(xs7Var) | ((i2 & 896) == 256) | uu5Var.i(ns7Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new yh1((byte) 8, gt5Var, (Object) ns7Var, (Object) xs7Var);
                uu5Var.t0(objT);
            }
            jn4.d(ns7Var, xs7Var, (gt5) objT, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xy2((Object) ns7Var, (Object) xs7Var, (Object) gt5Var, i, (byte) 4);
        }
    }

    public static final k3b d0(int i, int i2, uu5 uu5Var) {
        byte b2 = 1;
        float f = (i2 & 1) != 0 ? 0.96f : 0.92f;
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = tb2.h(uu5Var);
        }
        c3a c3aVar = (c3a) objT;
        c30 c30VarB0 = b0(c3aVar, f, uu5Var, ((i << 3) & 112) | 6, 0);
        boolean zG = uu5Var.g(c30VarB0);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj) {
            objT2 = new wm1(c30VarB0, b2);
            uu5Var.t0(objT2);
        }
        return new k3b(c3aVar, ick.Z(pr9.q, (gt5) objT2));
    }

    public static final b1d e(long j, long j2) {
        return new b1d(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public static final vm1 e0(boolean z, et5 et5Var, uu5 uu5Var) {
        et5Var.getClass();
        return p0((l76) uu5Var.k(x13.h), z, et5Var);
    }

    public static final b1d f(float f, long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new b1d(Float.intBitsToFloat(i) - f, Float.intBitsToFloat(i2) - f, Float.intBitsToFloat(i) + f, Float.intBitsToFloat(i2) + f);
    }

    public static final void f0(float f, String str) {
        if (Math.abs(f) > Float.MAX_VALUE || f < 0.0f) {
            ds.g(str.concat(" must be finite and non-negative"));
        }
    }

    public static final b1d g(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new b1d(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2));
    }

    public static final void g0(float f, String str) {
        if (Float.isNaN(f) || Math.abs(f) > Float.MAX_VALUE || cf4.b(f, 0.0f) < 0) {
            ds.g(str.concat(" must be specified, finite, and non-negative"));
        }
    }

    public static final void h(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:80:0x0100  */
    /* JADX WARN: Code duplicated, block: B:83:0x0106  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    public static final t5h h0(t5h t5hVar, eh7 eh7Var) {
        long j;
        h4h h4hVar;
        int i;
        int i2;
        e5h e5hVar;
        f2g f2gVar = t5hVar.a;
        kn2 kn2Var = g2g.c;
        e4h e4hVar = f2gVar.b;
        if (e4hVar.equals(d4h.a)) {
            e4hVar = g2g.c;
        }
        e4h e4hVar2 = e4hVar;
        long j2 = f2gVar.c;
        if ((j2 & 1095216660480L) == 0) {
            j2 = g2g.a;
        }
        long j3 = j2;
        po5 po5Var = f2gVar.d;
        if (po5Var == null) {
            po5Var = po5.x;
        }
        po5 po5Var2 = po5Var;
        fo5 fo5Var = f2gVar.e;
        fo5 fo5Var2 = new fo5(fo5Var != null ? fo5Var.a : 0);
        io5 io5Var = f2gVar.f;
        io5 io5Var2 = new io5(io5Var != null ? io5Var.a : 65535);
        gn5 gn5Var = f2gVar.g;
        if (gn5Var == null) {
            gn5Var = gn5.q;
        }
        gn5 gn5Var2 = gn5Var;
        String str = f2gVar.h;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j4 = f2gVar.i;
        if ((j4 & 1095216660480L) == 0) {
            j4 = g2g.b;
        }
        long j5 = j4;
        ge1 ge1Var = f2gVar.j;
        float f = ge1Var != null ? ge1Var.a : 0.0f;
        ge1 ge1Var2 = new ge1(Float.isNaN(f) ? 0.0f : f);
        f4h f4hVar = f2gVar.k;
        if (f4hVar == null) {
            f4hVar = f4h.c;
        }
        f4h f4hVar2 = f4hVar;
        pd8 pd8Var = f2gVar.l;
        long j6 = f2gVar.m;
        long j7 = j6 != 16 ? j6 : 0L;
        j0h j0hVar = f2gVar.n;
        if (j0hVar == null) {
            j0hVar = j0h.b;
        }
        j0h j0hVar2 = j0hVar;
        wie wieVar = f2gVar.o;
        if (wieVar == null) {
            wieVar = wie.d;
        }
        wie wieVar2 = wieVar;
        dkb dkbVar = f2gVar.p;
        qh4 qh4Var = f2gVar.q;
        if (qh4Var == null) {
            qh4Var = zb5.a;
        }
        f2g f2gVar2 = new f2g(e4hVar2, j3, po5Var2, fo5Var2, io5Var2, gn5Var2, str2, j5, ge1Var2, f4hVar2, pd8Var, j7, j0hVar2, wieVar2, dkbVar, qh4Var);
        t3b t3bVar = t5hVar.b;
        int i3 = u3b.b;
        int i4 = t3bVar.b;
        int i5 = 5;
        if (i4 == 0) {
            i4 = 5;
        }
        int i6 = t3bVar.c;
        if (i6 != 3) {
            if (i6 == 0) {
                int iOrdinal = eh7Var.ordinal();
                if (iOrdinal == 0) {
                    i6 = 1;
                } else {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return null;
                    }
                    i5 = 2;
                }
            }
            j = t3bVar.d;
            if ((j & 1095216660480L) == 0) {
                j = u3b.a;
            }
            h4hVar = t3bVar.e;
            if (h4hVar == null) {
                h4hVar = h4h.c;
            }
            pjb pjbVar = t3bVar.f;
            yu7 yu7Var = t3bVar.g;
            i = t3bVar.h;
            if (i == 0) {
                i = ku7.b;
            }
            i2 = t3bVar.i;
            if (i2 == 0) {
                i2 = 1;
            }
            e5hVar = t3bVar.j;
            if (e5hVar == null) {
                e5hVar = e5h.c;
            }
            return new t5h(f2gVar2, new t3b(i4, i6, j, h4hVar, pjbVar, yu7Var, i, i2, e5hVar), t5hVar.c);
        }
        int iOrdinal2 = eh7Var.ordinal();
        if (iOrdinal2 == 0) {
            i5 = 4;
        } else if (iOrdinal2 != 1) {
            qp3.c();
            return null;
        }
        i6 = i5;
        j = t3bVar.d;
        if ((j & 1095216660480L) == 0) {
            j = u3b.a;
        }
        h4hVar = t3bVar.e;
        if (h4hVar == null) {
            h4hVar = h4h.c;
        }
        pjb pjbVar2 = t3bVar.f;
        yu7 yu7Var2 = t3bVar.g;
        i = t3bVar.h;
        if (i == 0) {
            i = ku7.b;
        }
        i2 = t3bVar.i;
        if (i2 == 0) {
            i2 = 1;
        }
        e5hVar = t3bVar.j;
        if (e5hVar == null) {
            e5hVar = e5h.c;
        }
        return new t5h(f2gVar2, new t3b(i4, i6, j, h4hVar, pjbVar2, yu7Var2, i, i2, e5hVar), t5hVar.c);
    }

    public static final Drawable i(qt6 qt6Var, Resources resources) {
        if (qt6Var instanceof vh4) {
            return ((vh4) qt6Var).e();
        }
        return qt6Var instanceof ti1 ? new BitmapDrawable(resources, ((ti1) qt6Var).a) : new nc(qt6Var, (byte) 1);
    }

    public static final boolean i0(dh7 dh7Var, float[] fArr) {
        dh7Var.getClass();
        fArr.getClass();
        try {
            vl8.e(fArr);
            dh7Var.r(fArr);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final qt6 j(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? new ti1(((BitmapDrawable) drawable).getBitmap()) : new vh4(drawable);
    }

    public static final String j0(int i, int i2, String str) {
        str.getClass();
        return str + ":" + i + ":" + i2;
    }

    public static String k(int i, int i2, String str) {
        if (i < 0) {
            return i53.C("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return i53.C("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ds.i(bjb.C(i2, "negative size: "));
        return null;
    }

    public static final byte[] k0(Set set) throws IOException {
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    e63 e63Var = (e63) it.next();
                    objectOutputStream.writeUTF(e63Var.a().toString());
                    objectOutputStream.writeBoolean(e63Var.b());
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    nal.g(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                nal.g(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }

    public static rg5 l(rg5 rg5Var, int i) {
        hp1 hp1Var;
        if (i < 0 && i != -2 && i != -1) {
            ds.g(bjb.C(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i == -1) {
            i = 0;
            hp1Var = hp1.t;
        } else {
            hp1Var = hp1.q;
        }
        int i2 = i;
        hp1 hp1Var2 = hp1Var;
        return rg5Var instanceof gu5 ? gu5.c((gu5) rg5Var, null, i2, hp1Var2, 1) : new b42(rg5Var, null, i2, hp1Var2, 2);
    }

    public static final int l0(dck dckVar) {
        dckVar.getClass();
        int iOrdinal = dckVar.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3) {
                    i = 4;
                    if (iOrdinal != 4) {
                        if (iOrdinal == 5) {
                            return 5;
                        }
                        qp3.c();
                        return 0;
                    }
                }
            }
        }
        return i;
    }

    public static final LinkedHashSet m(byte[] bArr) throws IOException {
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i = objectInputStream.readInt();
                    for (int i2 = 0; i2 < i; i2++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z = objectInputStream.readBoolean();
                        uri.getClass();
                        linkedHashSet.add(new e63(z, uri));
                    }
                    objectInputStream.close();
                    byteArrayInputStream.close();
                    return linkedHashSet;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        nal.g(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                nal.g(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static final k3b m0(Object obj, Object obj2) {
        return new k3b(obj, obj2);
    }

    public static final float n(ev3 ev3Var, float f, float f2) {
        return ((f30) new ixi(ev3Var.a).a(new f30(f), new f30(f2))).a;
    }

    public static Bitmap n0(qt6 qt6Var) {
        int iB = qt6Var.b();
        int iA = qt6Var.a();
        boolean z = qt6Var instanceof ti1;
        Bitmap.Config config = z ? ((ti1) qt6Var).a.getConfig() : null;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (z) {
            Bitmap bitmap = ((ti1) qt6Var).a;
            if (bitmap.getWidth() == iB && bitmap.getHeight() == iA && bitmap.getConfig() == config) {
                return bitmap;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iA, config);
        qt6Var.d(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static void o(Object obj, String str, boolean z) {
        if (z) {
            return;
        }
        ds.i(i53.C(str, obj));
    }

    public static final eaa o0(byte[] bArr) throws IOException {
        bArr.getClass();
        if (Build.VERSION.SDK_INT < 28 || bArr.length == 0) {
            return new eaa(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i = objectInputStream.readInt();
                int[] iArr = new int[i];
                for (int i2 = 0; i2 < i; i2++) {
                    iArr[i2] = objectInputStream.readInt();
                }
                int i3 = objectInputStream.readInt();
                int[] iArr2 = new int[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    iArr2[i4] = objectInputStream.readInt();
                }
                eaa eaaVarF = l50.f(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return eaaVarF;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    nal.g(objectInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                nal.g(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static void p(Object obj, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static final vm1 p0(l76 l76Var, boolean z, et5 et5Var) {
        l76Var.getClass();
        et5Var.getClass();
        return new vm1(l76Var, z, et5Var);
    }

    public static void q(boolean z) {
        if (z) {
            return;
        }
        vbd.q();
    }

    public static final bdk q0(List list, bdk bdkVar) {
        bdk bdkVarB;
        list.getClass();
        boolean zC = bdkVar.e.c("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        boolean zC2 = bdkVar.e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        boolean zC3 = bdkVar.e.c("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (!zC && zC2 && zC3) {
            String str = bdkVar.c;
            kn3 kn3Var = new kn3((byte) 0);
            ln3 ln3Var = bdkVar.e;
            ln3Var.getClass();
            kn3Var.d(ln3Var.a);
            kn3Var.a.put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
            bdkVarB = bdk.b(bdkVar, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", kn3Var.b(), 0, 0L, 0, 0, 0L, 0, 33554411);
        } else {
            bdkVarB = bdkVar;
        }
        if (Build.VERSION.SDK_INT <= 25) {
            f63 f63Var = bdkVarB.j;
            String str2 = bdkVarB.c;
            if (!e77.i(str2, ConstraintTrackingWorker.class.getName()) && (f63Var.e || f63Var.f)) {
                kn3 kn3Var2 = new kn3((byte) 0);
                ln3 ln3Var2 = bdkVarB.e;
                ln3Var2.getClass();
                kn3Var2.d(ln3Var2.a);
                kn3Var2.a.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str2);
                return bdk.b(bdkVarB, null, null, ConstraintTrackingWorker.class.getName(), kn3Var2.b(), 0, 0L, 0, 0, 0L, 0, 33554411);
            }
        }
        return bdkVarB;
    }

    public static void r(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        ds.i(i53.C(str, objArr));
    }

    public static final void s(long j, long j2, long j3) {
        if (j2 < 0 || j3 > j) {
            StringBuilder sbU = bjb.u(j2, "startIndex (", ") and endIndex (");
            sbU.append(j3);
            sbU.append(") must be within the range [0..size(");
            sbU.append(j);
            sbU.append("))");
            throw new IndexOutOfBoundsException(sbU.toString());
        }
        if (j2 <= j3) {
            return;
        }
        StringBuilder sbU2 = bjb.u(j2, "startIndex (", ") > endIndex (");
        sbU2.append(j3);
        sbU2.append(')');
        throw new IllegalArgumentException(sbU2.toString());
    }

    public static final void t(WorkDatabase workDatabase, n33 n33Var, ubk ubkVar) {
        int i;
        workDatabase.getClass();
        n33Var.getClass();
        ArrayList arrayListR = bn1.R(ubkVar);
        boolean z = false;
        int i2 = 0;
        while (!arrayListR.isEmpty()) {
            List list = ((ubk) vl2.A0(arrayListR)).d;
            list.getClass();
            if (list.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (!((yck) it.next()).b.j.i.isEmpty() && (i = i + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
            }
            i2 += i;
        }
        if (i2 != 0) {
            int iIntValue = ((Number) bki.P(workDatabase.w().a, true, false, new bwj((byte) 16, z))).intValue();
            if (iIntValue + i2 <= 8) {
                return;
            }
            ds.i(cg5.j(iIntValue, i2, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: 8;\nalready enqueued count: ", ";\ncurrent enqueue operation count: ", ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
        }
    }

    public static void u(int i, int i2) {
        String strC;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strC = i53.C("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ds.i(bjb.C(i2, "negative size: "));
                    return;
                }
                strC = i53.C("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static void v(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    public static void w(h78 h78Var, String str, Object obj) {
        if (h78Var != null) {
            return;
        }
        vbd.s(i53.C(str, obj));
    }

    public static void x(String str, Object obj) {
        if (obj != null) {
            return;
        }
        vbd.s(str);
    }

    public static final void y(long j, long j2) {
        if (0 > j || j < j2 || j2 < 0) {
            ds.i(cg5.q(bjb.u(j2, "offset (0) and byteCount (", ") are not within the range [0..size("), j, "))"));
        }
    }

    public static void z(int i, int i2) {
        if (i < 0 || i > i2) {
            ds.l(k(i, i2, "index"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0311  */
    /* JADX WARN: Code duplicated, block: B:106:0x0319  */
    /* JADX WARN: Code duplicated, block: B:107:0x031b  */
    /* JADX WARN: Code duplicated, block: B:109:0x031e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0324  */
    /* JADX WARN: Code duplicated, block: B:113:0x0327  */
    /* JADX WARN: Code duplicated, block: B:114:0x0330  */
    /* JADX WARN: Code duplicated, block: B:117:0x0339 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x034f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0364  */
    /* JADX WARN: Code duplicated, block: B:125:0x036d  */
    /* JADX WARN: Code duplicated, block: B:127:0x037b  */
    /* JADX WARN: Code duplicated, block: B:129:0x038a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0395  */
    /* JADX WARN: Code duplicated, block: B:133:0x039a  */
    /* JADX WARN: Code duplicated, block: B:136:0x023b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0309 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0301 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x0213  */
    /* JADX WARN: Code duplicated, block: B:60:0x0221  */
    /* JADX WARN: Code duplicated, block: B:62:0x0226  */
    /* JADX WARN: Code duplicated, block: B:71:0x0260  */
    /* JADX WARN: Code duplicated, block: B:74:0x026a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x0274  */
    /* JADX WARN: Code duplicated, block: B:80:0x0277 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0285  */
    /* JADX WARN: Code duplicated, block: B:87:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:93:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:95:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f0  */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x034f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0285, please report this as an issue */
    public final ola G(JSONObject jSONObject, Map map, kag kagVar) throws JSONException {
        String strL;
        String str;
        JSONArray jSONArray;
        String string;
        JSONObject jSONObjectOptJSONObject;
        tmi tmiVar;
        tmi tmiVar2;
        LinkedHashMap linkedHashMap;
        int length;
        int i;
        Map mapN0;
        JSONObject jSONObjectOptJSONObject2;
        nla nlaVar;
        JSONObject jSONObjectOptJSONObject3;
        mla mlaVar;
        ila ilaVar;
        ila ilaVarP;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObject2;
        Integer numValueOf;
        se8 se8Var;
        JSONObject jSONObject3;
        String string2;
        JSONObject jSONObjectOptJSONObject5;
        Map map2;
        JSONArray jSONArray2;
        hqb hqbVar;
        ArrayList arrayList;
        int length2;
        int i2;
        JSONObject jSONObjectOptJSONObject6;
        q9b q9bVar;
        q9b q9bVar2;
        JSONObject jSONObjectOptJSONObject7;
        boolean z;
        URL urlF;
        ila ilaVar2;
        se8 se8Var2;
        int i3;
        String str2;
        se8 se8Var3;
        String string3;
        oag oagVarJ;
        h1b h1bVarI;
        URL urlF2;
        hqb hqbVar2;
        z0b z0bVar;
        kagVar.getClass();
        qe8 qe8Var = qe8.DEBUG;
        zh zhVar = new zh(qe8Var, map, (byte) 21);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    try {
                        hb7 hb7Var = hc7.a;
                        String string4 = jSONObjectOptJSONObject.toString();
                        string4.getClass();
                        hb7Var.getClass();
                        tmiVar = (tmi) hb7Var.b(tmi.Companion.serializer(), string4);
                    } catch (Throwable th) {
                        Log.e("[Purchases] - ERROR", "Error deserializing ui_config", th);
                        tmiVar = null;
                    }
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ0 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null || strJ0 == null) {
                                se8Var = se8.WARN;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                                }
                                nlaVar = null;
                            } else {
                                nlaVar = new nla(numValueOf.intValue(), strJ0);
                            }
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray3 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar3 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i4 = length2;
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                        jSONObject4.getClass();
                        string3 = jSONObject4.getString("identifier");
                        JSONArray jSONArray4 = jSONArray2;
                        int i5 = i2;
                        oagVarJ = J(map, jSONObject4);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject4);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i5 + 1;
                        length2 = i4;
                        jSONArray2 = jSONArray4;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        try {
                            hb7 hb7Var2 = hc7.a;
                            String string5 = jSONObjectOptJSONObject6.toString();
                            string5.getClass();
                            hb7Var2.getClass();
                            q9bVar = (q9b) hb7Var2.b(q9b.Companion.serializer(), string5);
                        } catch (Exception e) {
                            Log.e("[Purchases] - ERROR", "Error deserializing paywall data", e);
                            q9bVar = null;
                        }
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null && tmiVar3 != null && uh7.G(jSONObjectOptJSONObject7)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null && tmiVar3 != null && !z) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        ilaVar2 = null;
                    } else {
                        String string6 = jSONObject3.getString("description");
                        string6.getClass();
                        ilaVar2 = new ila(string2, string6, map2, arrayList, q9bVar2, urlF);
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL2 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string7 = jSONObject3.getString("identifier");
                            string7.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL2, String.format(str2, Arrays.copyOf(new Object[]{string7}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray3;
                    tmiVar2 = tmiVar3;
                    break;
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var3 = hc7.a;
                    String string8 = jSONObjectOptJSONObject.toString();
                    string8.getClass();
                    hb7Var3.getClass();
                    tmiVar = (tmi) hb7Var3.b(tmi.Companion.serializer(), string8);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ1 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY2 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY2, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray5 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar4 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i6 = length2;
                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i2);
                        jSONObject5.getClass();
                        string3 = jSONObject5.getString("identifier");
                        JSONArray jSONArray6 = jSONArray2;
                        int i7 = i2;
                        oagVarJ = J(map, jSONObject5);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject5);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i7 + 1;
                        length2 = i6;
                        jSONArray2 = jSONArray6;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var4 = hc7.a;
                        String string9 = jSONObjectOptJSONObject6.toString();
                        string9.getClass();
                        hb7Var4.getClass();
                        q9bVar = (q9b) hb7Var4.b(q9b.Companion.serializer(), string9);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string10 = jSONObject3.getString("description");
                        string10.getClass();
                        ilaVar2 = new ila(string2, string10, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL3 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string11 = jSONObject3.getString("identifier");
                            string11.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL3, String.format(str2, Arrays.copyOf(new Object[]{string11}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray5;
                    tmiVar2 = tmiVar4;
                }
                break;
            case 3:
                se8 se8Var5 = se8.WARN;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.w(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var5 = hc7.a;
                    String string12 = jSONObjectOptJSONObject.toString();
                    string12.getClass();
                    hb7Var5.getClass();
                    tmiVar = (tmi) hb7Var5.b(tmi.Companion.serializer(), string12);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ2 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY3 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY3, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray7 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar5 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i8 = length2;
                        JSONObject jSONObject6 = jSONArray2.getJSONObject(i2);
                        jSONObject6.getClass();
                        string3 = jSONObject6.getString("identifier");
                        JSONArray jSONArray8 = jSONArray2;
                        int i9 = i2;
                        oagVarJ = J(map, jSONObject6);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject6);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i9 + 1;
                        length2 = i8;
                        jSONArray2 = jSONArray8;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var6 = hc7.a;
                        String string13 = jSONObjectOptJSONObject6.toString();
                        string13.getClass();
                        hb7Var6.getClass();
                        q9bVar = (q9b) hb7Var6.b(q9b.Companion.serializer(), string13);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string14 = jSONObject3.getString("description");
                        string14.getClass();
                        ilaVar2 = new ila(string2, string14, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL4 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string15 = jSONObject3.getString("identifier");
                            string15.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL4, String.format(str2, Arrays.copyOf(new Object[]{string15}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray7;
                    tmiVar2 = tmiVar5;
                }
                break;
            case 4:
                se8 se8Var6 = se8.INFO;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    Log.i(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var7 = hc7.a;
                    String string16 = jSONObjectOptJSONObject.toString();
                    string16.getClass();
                    hb7Var7.getClass();
                    tmiVar = (tmi) hb7Var7.b(tmi.Companion.serializer(), string16);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ3 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY4 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY4, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray9 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar6 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i10 = length2;
                        JSONObject jSONObject7 = jSONArray2.getJSONObject(i2);
                        jSONObject7.getClass();
                        string3 = jSONObject7.getString("identifier");
                        JSONArray jSONArray10 = jSONArray2;
                        int i11 = i2;
                        oagVarJ = J(map, jSONObject7);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject7);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i11 + 1;
                        length2 = i10;
                        jSONArray2 = jSONArray10;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var8 = hc7.a;
                        String string17 = jSONObjectOptJSONObject6.toString();
                        string17.getClass();
                        hb7Var8.getClass();
                        q9bVar = (q9b) hb7Var8.b(q9b.Companion.serializer(), string17);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string18 = jSONObject3.getString("description");
                        string18.getClass();
                        ilaVar2 = new ila(string2, string18, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL5 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string19 = jSONObject3.getString("identifier");
                            string19.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL5, String.format(str2, Arrays.copyOf(new Object[]{string19}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray9;
                    tmiVar2 = tmiVar6;
                }
                break;
            case 5:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var9 = hc7.a;
                    String string110 = jSONObjectOptJSONObject.toString();
                    string110.getClass();
                    hb7Var9.getClass();
                    tmiVar = (tmi) hb7Var9.b(tmi.Companion.serializer(), string110);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ4 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY5 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY5, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray11 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar7 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i12 = length2;
                        JSONObject jSONObject8 = jSONArray2.getJSONObject(i2);
                        jSONObject8.getClass();
                        string3 = jSONObject8.getString("identifier");
                        JSONArray jSONArray12 = jSONArray2;
                        int i13 = i2;
                        oagVarJ = J(map, jSONObject8);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject8);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i13 + 1;
                        length2 = i12;
                        jSONArray2 = jSONArray12;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var10 = hc7.a;
                        String string111 = jSONObjectOptJSONObject6.toString();
                        string111.getClass();
                        hb7Var10.getClass();
                        q9bVar = (q9b) hb7Var10.b(q9b.Companion.serializer(), string111);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string112 = jSONObject3.getString("description");
                        string112.getClass();
                        ilaVar2 = new ila(string2, string112, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL6 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string113 = jSONObject3.getString("identifier");
                            string113.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL6, String.format(str2, Arrays.copyOf(new Object[]{string113}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray11;
                    tmiVar2 = tmiVar7;
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var11 = hc7.a;
                    String string114 = jSONObjectOptJSONObject.toString();
                    string114.getClass();
                    hb7Var11.getClass();
                    tmiVar = (tmi) hb7Var11.b(tmi.Companion.serializer(), string114);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ5 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY6 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY6, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray13 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar8 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i14 = length2;
                        JSONObject jSONObject9 = jSONArray2.getJSONObject(i2);
                        jSONObject9.getClass();
                        string3 = jSONObject9.getString("identifier");
                        JSONArray jSONArray14 = jSONArray2;
                        int i15 = i2;
                        oagVarJ = J(map, jSONObject9);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject9);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i15 + 1;
                        length2 = i14;
                        jSONArray2 = jSONArray14;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var12 = hc7.a;
                        String string115 = jSONObjectOptJSONObject6.toString();
                        string115.getClass();
                        hb7Var12.getClass();
                        q9bVar = (q9b) hb7Var12.b(q9b.Companion.serializer(), string115);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string116 = jSONObject3.getString("description");
                        string116.getClass();
                        ilaVar2 = new ila(string2, string116, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL7 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string117 = jSONObject3.getString("identifier");
                            string117.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL7, String.format(str2, Arrays.copyOf(new Object[]{string117}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray13;
                    tmiVar2 = tmiVar8;
                }
                break;
            case 7:
                se8 se8Var8 = se8.INFO;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.i(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var13 = hc7.a;
                    String string118 = jSONObjectOptJSONObject.toString();
                    string118.getClass();
                    hb7Var13.getClass();
                    tmiVar = (tmi) hb7Var13.b(tmi.Companion.serializer(), string118);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ6 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY7 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY7, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray15 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar9 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i16 = length2;
                        JSONObject jSONObject10 = jSONArray2.getJSONObject(i2);
                        jSONObject10.getClass();
                        string3 = jSONObject10.getString("identifier");
                        JSONArray jSONArray16 = jSONArray2;
                        int i17 = i2;
                        oagVarJ = J(map, jSONObject10);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject10);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i17 + 1;
                        length2 = i16;
                        jSONArray2 = jSONArray16;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var14 = hc7.a;
                        String string119 = jSONObjectOptJSONObject6.toString();
                        string119.getClass();
                        hb7Var14.getClass();
                        q9bVar = (q9b) hb7Var14.b(q9b.Companion.serializer(), string119);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string1110 = jSONObject3.getString("description");
                        string1110.getClass();
                        ilaVar2 = new ila(string2, string1110, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL8 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string1111 = jSONObject3.getString("identifier");
                            string1111.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL8, String.format(str2, Arrays.copyOf(new Object[]{string1111}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray15;
                    tmiVar2 = tmiVar9;
                }
                break;
            case 8:
                se8 se8Var9 = se8.DEBUG;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    strL = bjb.l(se8Var9, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var15 = hc7.a;
                    String string1112 = jSONObjectOptJSONObject.toString();
                    string1112.getClass();
                    hb7Var15.getClass();
                    tmiVar = (tmi) hb7Var15.b(tmi.Companion.serializer(), string1112);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ7 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY8 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY8, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray17 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar10 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i18 = length2;
                        JSONObject jSONObject11 = jSONArray2.getJSONObject(i2);
                        jSONObject11.getClass();
                        string3 = jSONObject11.getString("identifier");
                        JSONArray jSONArray18 = jSONArray2;
                        int i19 = i2;
                        oagVarJ = J(map, jSONObject11);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject11);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i19 + 1;
                        length2 = i18;
                        jSONArray2 = jSONArray18;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var16 = hc7.a;
                        String string1113 = jSONObjectOptJSONObject6.toString();
                        string1113.getClass();
                        hb7Var16.getClass();
                        q9bVar = (q9b) hb7Var16.b(q9b.Companion.serializer(), string1113);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string1114 = jSONObject3.getString("description");
                        string1114.getClass();
                        ilaVar2 = new ila(string2, string1114, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL9 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string1115 = jSONObject3.getString("identifier");
                            string1115.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL9, String.format(str2, Arrays.copyOf(new Object[]{string1115}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray17;
                    tmiVar2 = tmiVar10;
                }
                break;
            case 9:
                se8 se8Var10 = se8.DEBUG;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    strL = bjb.l(se8Var10, new StringBuilder("[Purchases] - "));
                    str = (String) zhVar.b();
                    Log.d(strL, str);
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var17 = hc7.a;
                    String string1116 = jSONObjectOptJSONObject.toString();
                    string1116.getClass();
                    hb7Var17.getClass();
                    tmiVar = (tmi) hb7Var17.b(tmi.Companion.serializer(), string1116);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ8 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY9 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY9, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray19 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar11 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i110 = length2;
                        JSONObject jSONObject12 = jSONArray2.getJSONObject(i2);
                        jSONObject12.getClass();
                        string3 = jSONObject12.getString("identifier");
                        JSONArray jSONArray110 = jSONArray2;
                        int i111 = i2;
                        oagVarJ = J(map, jSONObject12);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject12);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i111 + 1;
                        length2 = i110;
                        jSONArray2 = jSONArray110;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var18 = hc7.a;
                        String string1117 = jSONObjectOptJSONObject6.toString();
                        string1117.getClass();
                        hb7Var18.getClass();
                        q9bVar = (q9b) hb7Var18.b(q9b.Companion.serializer(), string1117);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string1118 = jSONObject3.getString("description");
                        string1118.getClass();
                        ilaVar2 = new ila(string2, string1118, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL10 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string1119 = jSONObject3.getString("identifier");
                            string1119.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL10, String.format(str2, Arrays.copyOf(new Object[]{string1119}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray19;
                    tmiVar2 = tmiVar11;
                }
                break;
            case 10:
                se8 se8Var11 = se8.WARN;
                if (m23.a.compareTo(se8Var11) <= 0) {
                    Log.w(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var19 = hc7.a;
                    String string11110 = jSONObjectOptJSONObject.toString();
                    string11110.getClass();
                    hb7Var19.getClass();
                    tmiVar = (tmi) hb7Var19.b(tmi.Companion.serializer(), string11110);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ9 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY10 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY10, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray111 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar12 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i112 = length2;
                        JSONObject jSONObject13 = jSONArray2.getJSONObject(i2);
                        jSONObject13.getClass();
                        string3 = jSONObject13.getString("identifier");
                        JSONArray jSONArray112 = jSONArray2;
                        int i113 = i2;
                        oagVarJ = J(map, jSONObject13);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject13);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i113 + 1;
                        length2 = i112;
                        jSONArray2 = jSONArray112;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var110 = hc7.a;
                        String string11111 = jSONObjectOptJSONObject6.toString();
                        string11111.getClass();
                        hb7Var110.getClass();
                        q9bVar = (q9b) hb7Var110.b(q9b.Companion.serializer(), string11111);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string11112 = jSONObject3.getString("description");
                        string11112.getClass();
                        ilaVar2 = new ila(string2, string11112, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL11 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string11113 = jSONObject3.getString("identifier");
                            string11113.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL11, String.format(str2, Arrays.copyOf(new Object[]{string11113}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray111;
                    tmiVar2 = tmiVar12;
                }
                break;
            case 11:
                se8 se8Var12 = se8.WARN;
                if (m23.a.compareTo(se8Var12) <= 0) {
                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var111 = hc7.a;
                    String string11114 = jSONObjectOptJSONObject.toString();
                    string11114.getClass();
                    hb7Var111.getClass();
                    tmiVar = (tmi) hb7Var111.b(tmi.Companion.serializer(), string11114);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ10 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY11 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY11, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray113 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar13 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i114 = length2;
                        JSONObject jSONObject14 = jSONArray2.getJSONObject(i2);
                        jSONObject14.getClass();
                        string3 = jSONObject14.getString("identifier");
                        JSONArray jSONArray114 = jSONArray2;
                        int i115 = i2;
                        oagVarJ = J(map, jSONObject14);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject14);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i115 + 1;
                        length2 = i114;
                        jSONArray2 = jSONArray114;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var112 = hc7.a;
                        String string11115 = jSONObjectOptJSONObject6.toString();
                        string11115.getClass();
                        hb7Var112.getClass();
                        q9bVar = (q9b) hb7Var112.b(q9b.Companion.serializer(), string11115);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string11116 = jSONObject3.getString("description");
                        string11116.getClass();
                        ilaVar2 = new ila(string2, string11116, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL12 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string11117 = jSONObject3.getString("identifier");
                            string11117.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL12, String.format(str2, Arrays.copyOf(new Object[]{string11117}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray113;
                    tmiVar2 = tmiVar13;
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var113 = hc7.a;
                    String string11118 = jSONObjectOptJSONObject.toString();
                    string11118.getClass();
                    hb7Var113.getClass();
                    tmiVar = (tmi) hb7Var113.b(tmi.Companion.serializer(), string11118);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ11 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY12 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY12, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray115 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar14 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i116 = length2;
                        JSONObject jSONObject15 = jSONArray2.getJSONObject(i2);
                        jSONObject15.getClass();
                        string3 = jSONObject15.getString("identifier");
                        JSONArray jSONArray116 = jSONArray2;
                        int i117 = i2;
                        oagVarJ = J(map, jSONObject15);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject15);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i117 + 1;
                        length2 = i116;
                        jSONArray2 = jSONArray116;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var114 = hc7.a;
                        String string11119 = jSONObjectOptJSONObject6.toString();
                        string11119.getClass();
                        hb7Var114.getClass();
                        q9bVar = (q9b) hb7Var114.b(q9b.Companion.serializer(), string11119);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string111110 = jSONObject3.getString("description");
                        string111110.getClass();
                        ilaVar2 = new ila(string2, string111110, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL13 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string111111 = jSONObject3.getString("identifier");
                            string111111.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL13, String.format(str2, Arrays.copyOf(new Object[]{string111111}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray115;
                    tmiVar2 = tmiVar14;
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var13 = se8.WARN;
                if (m23.a.compareTo(se8Var13) <= 0) {
                    Log.w(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                }
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var115 = hc7.a;
                    String string111112 = jSONObjectOptJSONObject.toString();
                    string111112.getClass();
                    hb7Var115.getClass();
                    tmiVar = (tmi) hb7Var115.b(tmi.Companion.serializer(), string111112);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ12 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY13 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY13, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray117 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar15 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i118 = length2;
                        JSONObject jSONObject16 = jSONArray2.getJSONObject(i2);
                        jSONObject16.getClass();
                        string3 = jSONObject16.getString("identifier");
                        JSONArray jSONArray118 = jSONArray2;
                        int i119 = i2;
                        oagVarJ = J(map, jSONObject16);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject16);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i119 + 1;
                        length2 = i118;
                        jSONArray2 = jSONArray118;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var116 = hc7.a;
                        String string111113 = jSONObjectOptJSONObject6.toString();
                        string111113.getClass();
                        hb7Var116.getClass();
                        q9bVar = (q9b) hb7Var116.b(q9b.Companion.serializer(), string111113);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string111114 = jSONObject3.getString("description");
                        string111114.getClass();
                        ilaVar2 = new ila(string2, string111114, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL14 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string111115 = jSONObject3.getString("identifier");
                            string111115.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL14, String.format(str2, Arrays.copyOf(new Object[]{string111115}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray117;
                    tmiVar2 = tmiVar15;
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                jSONArray = jSONObject.getJSONArray("offerings");
                string = jSONObject.getString("current_offering_id");
                jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_config");
                if (jSONObjectOptJSONObject != null) {
                    hb7 hb7Var117 = hc7.a;
                    String string111116 = jSONObjectOptJSONObject.toString();
                    string111116.getClass();
                    hb7Var117.getClass();
                    tmiVar = (tmi) hb7Var117.b(tmi.Companion.serializer(), string111116);
                    tmiVar2 = tmiVar;
                } else {
                    tmiVar2 = null;
                }
                linkedHashMap = new LinkedHashMap();
                length = jSONArray.length();
                i = 0;
                while (true) {
                    mapN0 = np4.q;
                    if (i < length) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("targeting");
                        if (jSONObjectOptJSONObject2 == null) {
                            nlaVar = null;
                        } else {
                            if (jSONObjectOptJSONObject2.has("revision")) {
                                jSONObject2 = jSONObjectOptJSONObject2;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 == null) {
                                numValueOf = null;
                            } else {
                                if (jSONObject2.isNull("revision")) {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.getInt("revision"));
                                } else {
                                    numValueOf = null;
                                }
                            }
                            String strJ13 = v7h.j0("rule_id", jSONObjectOptJSONObject2);
                            if (numValueOf != null) {
                            }
                            se8Var = se8.WARN;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.w("[Purchases] - " + se8Var.name(), "Error while parsing targeting - skipping");
                            }
                            nlaVar = null;
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("placements");
                        if (jSONObjectOptJSONObject3 != null) {
                            String strY14 = v7h.Y("fallback_offering_id", jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("offering_ids_by_placement");
                            if (jSONObjectOptJSONObject4 != null) {
                                mapN0 = v7h.n0(v7h.q0(jSONObjectOptJSONObject4, false));
                            }
                            mlaVar = new mla(strY14, mapN0);
                        } else {
                            mlaVar = null;
                        }
                        ilaVar = (ila) linkedHashMap.get(string);
                        if (ilaVar != null) {
                            ilaVarP = gk7.P(ilaVar, nlaVar);
                        } else {
                            ilaVarP = null;
                        }
                        return new ola(ilaVarP, linkedHashMap, mlaVar, nlaVar);
                    }
                    jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.getClass();
                    string2 = jSONObject3.getString("identifier");
                    jSONObjectOptJSONObject5 = jSONObject3.optJSONObject("metadata");
                    if (jSONObjectOptJSONObject5 != null) {
                        mapN0 = v7h.q0(jSONObjectOptJSONObject5, true);
                    }
                    map2 = mapN0;
                    jSONArray2 = jSONObject3.getJSONArray("packages");
                    string2.getClass();
                    hqbVar = new hqb(string2);
                    arrayList = new ArrayList();
                    JSONArray jSONArray119 = jSONArray;
                    length2 = jSONArray2.length();
                    tmi tmiVar16 = tmiVar2;
                    i2 = 0;
                    while (i2 < length2) {
                        int i1110 = length2;
                        JSONObject jSONObject17 = jSONArray2.getJSONObject(i2);
                        jSONObject17.getClass();
                        string3 = jSONObject17.getString("identifier");
                        JSONArray jSONArray1110 = jSONArray2;
                        int i1111 = i2;
                        oagVarJ = J(map, jSONObject17);
                        string3.getClass();
                        h1bVarI = uh7.I(string3);
                        urlF2 = uh7.F(jSONObject17);
                        if (oagVarJ != null) {
                            hqbVar2 = hqbVar;
                            z0bVar = new z0b(string3, h1bVarI, oagVarJ.h(hqbVar), hqbVar2, urlF2);
                        } else {
                            hqbVar2 = hqbVar;
                            z0bVar = null;
                        }
                        if (z0bVar != null) {
                            arrayList.add(z0bVar);
                        }
                        i2 = i1111 + 1;
                        length2 = i1110;
                        jSONArray2 = jSONArray1110;
                        hqbVar = hqbVar2;
                    }
                    jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("paywall");
                    if (jSONObjectOptJSONObject6 != null) {
                        hb7 hb7Var118 = hc7.a;
                        String string111117 = jSONObjectOptJSONObject6.toString();
                        string111117.getClass();
                        hb7Var118.getClass();
                        q9bVar = (q9b) hb7Var118.b(q9b.Companion.serializer(), string111117);
                        q9bVar2 = q9bVar;
                    } else {
                        q9bVar2 = null;
                    }
                    jSONObjectOptJSONObject7 = jSONObject3.optJSONObject("paywall_components");
                    if (jSONObjectOptJSONObject7 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObjectOptJSONObject7 != null) {
                        se8Var3 = se8.WARN;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.w("[Purchases] - " + se8Var3.name(), "Skipping paywall components data with unexpected shape for offering");
                        }
                    }
                    urlF = uh7.F(jSONObject3);
                    if (arrayList.isEmpty()) {
                        String string111118 = jSONObject3.getString("description");
                        string111118.getClass();
                        ilaVar2 = new ila(string2, string111118, map2, arrayList, q9bVar2, urlF);
                    } else {
                        ilaVar2 = null;
                    }
                    if (ilaVar2 != null) {
                        linkedHashMap.put(ilaVar2.a(), ilaVar2);
                    } else {
                        se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            String strL15 = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                            String string111119 = jSONObject3.getString("identifier");
                            string111119.getClass();
                            i3 = jla.a[kagVar.ordinal()];
                            if (i3 != 1) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Test Store products not being configured correctly in the RevenueCat dashboard.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else if (i3 != 2) {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or the store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            } else {
                                str2 = "There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty";
                            }
                            Log.w(strL15, String.format(str2, Arrays.copyOf(new Object[]{string111119}, 1)));
                        }
                    }
                    i++;
                    jSONArray = jSONArray119;
                    tmiVar2 = tmiVar16;
                }
                break;
            default:
                qp3.c();
                return null;
        }
    }

    public abstract oag J(Map map, JSONObject jSONObject);
}
