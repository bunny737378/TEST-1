package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class rzi extends tzi {
    public static rzi c;
    public static final fvg d = new fvg((byte) 4);
    public final Application b;

    public rzi(Application application) {
        this.b = application;
    }

    @Override // defpackage.tzi, defpackage.szi
    public final pzi a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // defpackage.tzi, defpackage.szi
    public final pzi b(Class cls, x2a x2aVar) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) x2aVar.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!mz.class.isAssignableFrom(cls)) {
            return qgl.H(cls);
        }
        ds.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final pzi d(Class cls, Application application) {
        if (!mz.class.isAssignableFrom(cls)) {
            return qgl.H(cls);
        }
        try {
            pzi pziVar = (pzi) cls.getConstructor(Application.class).newInstance(application);
            pziVar.getClass();
            return pziVar;
        } catch (IllegalAccessException e) {
            vbd.p("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            vbd.p("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            vbd.p("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            vbd.p("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
