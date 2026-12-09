package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class hki extends s06 {
    public static Class i = null;
    public static Constructor j = null;
    public static Method k = null;
    public static Method l = null;
    public static boolean m = false;

    public static boolean A0(int i2, Object obj, String str, boolean z) throws NoSuchMethodException {
        B0();
        try {
            return ((Boolean) k.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            w46.n(e);
            return false;
        }
    }

    public static void B0() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (m) {
            return;
        }
        m = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        j = constructor;
        i = cls;
        k = method2;
        l = method;
    }

    @Override // defpackage.s06
    public Typeface x(Context context, wn5 wn5Var, Resources resources, int i2) throws NoSuchMethodException {
        B0();
        try {
            Object objNewInstance = j.newInstance(null);
            for (xn5 xn5Var : wn5Var.a) {
                File fileJ = bn1.J(context);
                if (fileJ == null) {
                    return null;
                }
                try {
                    if (bn1.s(fileJ, resources, xn5Var.f)) {
                        if (A0(xn5Var.b, objNewInstance, fileJ.getPath(), xn5Var.c)) {
                            fileJ.delete();
                        }
                    }
                } catch (RuntimeException unused) {
                } finally {
                    fileJ.delete();
                }
                return null;
            }
            B0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) i, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) l.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                w46.n(e);
                return null;
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            w46.n(e2);
            return null;
        }
    }

    @Override // defpackage.s06
    public Typeface y(Context context, to5[] to5VarArr, int i2) {
        File file;
        Typeface typefaceCreateFromFile;
        if (to5VarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(s06.N(to5VarArr, i2).a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        File fileJ = bn1.J(context);
                        if (fileJ != null) {
                            try {
                                if (bn1.t(fileJ, fileInputStream)) {
                                    typefaceCreateFromFile = Typeface.createFromFile(fileJ.getPath());
                                    fileJ.delete();
                                } else {
                                    fileJ.delete();
                                    typefaceCreateFromFile = null;
                                }
                            } catch (RuntimeException unused2) {
                            } catch (Throwable th3) {
                                fileJ.delete();
                                throw th3;
                            }
                        } else {
                            typefaceCreateFromFile = null;
                        }
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused3) {
            }
        }
        return null;
    }
}
