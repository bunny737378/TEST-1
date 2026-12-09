package defpackage;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class end {
    public static final List a = bn1.O(Application.class, tmd.class);
    public static final List b = bn1.N(tmd.class);

    public static final Constructor a(Class cls, List list) {
        list.getClass();
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listE1 = ze0.e1(parameterTypes);
            if (list.equals(listE1)) {
                return constructor;
            }
            if (list.size() == listE1.size() && listE1.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final pzi b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (pzi) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            vbd.p("Failed to access ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            fn2.h("An exception happened in constructor of " + cls, e3.getCause());
            return null;
        }
    }
}
