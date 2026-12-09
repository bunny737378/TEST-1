package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class kki extends hki {
    public final Class n;
    public final Constructor o;
    public final Method p;
    public final Method q;
    public final Method r;
    public final Method s;
    public final Method t;

    public kki() throws NoSuchMethodException {
        Method methodG0;
        Constructor<?> constructor;
        Method methodF0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodF0 = F0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodG0 = G0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodG0 = null;
            constructor = null;
            methodF0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.n = cls;
        this.o = constructor;
        this.p = methodF0;
        this.q = method;
        this.r = method2;
        this.s = method3;
        this.t = methodG0;
    }

    public static Method F0(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    @Override // defpackage.s06
    public final Typeface A(Context context, Resources resources, int i, String str, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        if (this.p == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            return super.A(context, resources, i, str, i2);
        }
        try {
            objNewInstance = this.o.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!C0(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.s.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (E0(objNewInstance)) {
                return D0(objNewInstance);
            }
        }
        return null;
    }

    public final boolean C0(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.p.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface D0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.n, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.t.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean E0(Object obj) {
        try {
            return ((Boolean) this.r.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method G0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // defpackage.hki, defpackage.s06
    public final Typeface x(Context context, wn5 wn5Var, Resources resources, int i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        if (this.p == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            return super.x(context, wn5Var, resources, i);
        }
        try {
            objNewInstance = this.o.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            xn5[] xn5VarArr = wn5Var.a;
            int length = xn5VarArr.length;
            int i2 = 0;
            while (i2 < length) {
                xn5 xn5Var = xn5VarArr[i2];
                String str = xn5Var.a;
                int i3 = xn5Var.e;
                int i4 = xn5Var.b;
                boolean z = xn5Var.c;
                FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(xn5Var.d);
                kki kkiVar = this;
                Context context2 = context;
                if (kkiVar.C0(context2, objNewInstance, str, i3, i4, z ? 1 : 0, fontVariationAxisArrFromFontVariationSettings)) {
                    i2++;
                    this = kkiVar;
                    context = context2;
                } else {
                    try {
                        kkiVar.s.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            kki kkiVar2 = this;
            if (kkiVar2.E0(objNewInstance)) {
                return kkiVar2.D0(objNewInstance);
            }
        }
        return null;
    }

    @Override // defpackage.hki, defpackage.s06
    public final Typeface y(Context context, to5[] to5VarArr, int i) throws IllegalAccessException, InvocationTargetException {
        Object objNewInstance;
        Typeface typefaceD0;
        boolean zBooleanValue;
        if (to5VarArr.length >= 1) {
            if (this.p != null) {
                HashMap map = new HashMap();
                for (to5 to5Var : to5VarArr) {
                    if (to5Var.f == 0) {
                        Uri uri = to5Var.a;
                        if (!map.containsKey(uri)) {
                            map.put(uri, bn1.Q(context, uri));
                        }
                    }
                }
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                try {
                    objNewInstance = this.o.newInstance(null);
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                    objNewInstance = null;
                }
                if (objNewInstance != null) {
                    int length = to5VarArr.length;
                    int i2 = 0;
                    boolean z = false;
                    while (true) {
                        Method method = this.s;
                        if (i2 >= length) {
                            if (!z) {
                                method.invoke(objNewInstance, null);
                                break;
                            }
                            if (!E0(objNewInstance) || (typefaceD0 = D0(objNewInstance)) == null) {
                                break;
                                break;
                            }
                            return Typeface.create(typefaceD0, i);
                        }
                        to5 to5Var2 = to5VarArr[i2];
                        ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(to5Var2.a);
                        if (byteBuffer != null) {
                            try {
                                zBooleanValue = ((Boolean) this.q.invoke(objNewInstance, byteBuffer, Integer.valueOf(to5Var2.b), null, Integer.valueOf(to5Var2.c), Integer.valueOf(to5Var2.d ? 1 : 0))).booleanValue();
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                                zBooleanValue = false;
                            }
                            if (!zBooleanValue) {
                                method.invoke(objNewInstance, null);
                                break;
                            }
                            z = true;
                        }
                        i2++;
                        z = z;
                    }
                }
            } else {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
                to5 to5VarN = s06.N(to5VarArr, i);
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(to5VarN.a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(to5VarN.c).setItalic(to5VarN.d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
                }
            }
        }
        return null;
    }
}
