package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class iki extends s06 {
    public static final Class i;
    public static final Constructor j;
    public static final Method k;
    public static final Method l;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        j = constructor;
        i = cls;
        k = method2;
        l = method;
    }

    public static boolean A0(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) k.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface B0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) i, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) l.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean C0() {
        Method method = k;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    @Override // defpackage.s06
    public final Typeface x(Context context, wn5 wn5Var, Resources resources, int i2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = j.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (xn5 xn5Var : wn5Var.a) {
                int i3 = xn5Var.f;
                File fileJ = bn1.J(context);
                if (fileJ == null) {
                    map = null;
                } else {
                    try {
                        if (bn1.s(fileJ, resources, i3)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileJ);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                            fileJ.delete();
                        } else {
                            fileJ.delete();
                            map = null;
                        }
                    } catch (Throwable th3) {
                        fileJ.delete();
                        throw th3;
                    }
                }
                if (map != null && A0(objNewInstance, map, xn5Var.e, xn5Var.b, xn5Var.c)) {
                }
            }
            return B0(objNewInstance);
        }
        return null;
    }

    @Override // defpackage.s06
    public final Typeface y(Context context, to5[] to5VarArr, int i2) {
        Object objNewInstance;
        try {
            objNewInstance = j.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            rrf rrfVar = new rrf(0);
            for (to5 to5Var : to5VarArr) {
                Uri uri = to5Var.a;
                ByteBuffer byteBufferQ = (ByteBuffer) rrfVar.get(uri);
                if (byteBufferQ == null) {
                    byteBufferQ = bn1.Q(context, uri);
                    rrfVar.put(uri, byteBufferQ);
                }
                if (byteBufferQ != null && A0(objNewInstance, byteBufferQ, to5Var.b, to5Var.c, to5Var.d)) {
                }
            }
            Typeface typefaceB0 = B0(objNewInstance);
            if (typefaceB0 != null) {
                return Typeface.create(typefaceB0, i2);
            }
        }
        return null;
    }
}
