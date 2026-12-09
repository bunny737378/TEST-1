package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ayi {
    public final ve0 a;
    public final ve0 b;
    public final ve0 c;

    public ayi(ve0 ve0Var, ve0 ve0Var2, ve0 ve0Var3) {
        this.a = ve0Var;
        this.b = ve0Var2;
        this.c = ve0Var3;
    }

    public abstract byi a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        ve0 ve0Var = this.c;
        Class cls2 = (Class) ve0Var.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        ve0Var.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        ve0 ve0Var = this.a;
        Method method = (Method) ve0Var.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, ayi.class.getClassLoader()).getDeclaredMethod("read", ayi.class);
        ve0Var.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        ve0 ve0Var = this.b;
        Method method = (Method) ve0Var.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, ayi.class);
        ve0Var.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((byi) this).e.readParcelable(byi.class.getClassLoader());
    }

    public final cyi g() {
        String string = ((byi) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (cyi) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            fn2.h("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            fn2.h("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            fn2.h("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            fn2.h("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void h(int i);

    public final void i(cyi cyiVar) {
        if (cyiVar == null) {
            ((byi) this).e.writeString(null);
            return;
        }
        try {
            ((byi) this).e.writeString(b(cyiVar.getClass()).getName());
            byi byiVarA = a();
            try {
                d(cyiVar.getClass()).invoke(null, cyiVar, byiVarA);
                Parcel parcel = byiVarA.e;
                int i = byiVarA.i;
                if (i >= 0) {
                    int i2 = byiVarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                fn2.h("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                fn2.h("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                fn2.h("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                fn2.h("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            fn2.h(cyiVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
