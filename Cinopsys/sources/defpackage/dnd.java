package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class dnd implements szi {
    public final Application a;
    public final rzi b;
    public final Bundle c;
    public final ss7 d;
    public final pq6 e;

    public dnd(Application application, cnd cndVar, Bundle bundle) {
        rzi rziVar;
        this.e = cndVar.f();
        this.d = cndVar.h();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            rziVar = rzi.c;
            if (rziVar == null) {
                rziVar = new rzi(application);
                rzi.c = rziVar;
            }
        } else {
            rziVar = new rzi(null);
        }
        this.b = rziVar;
    }

    @Override // defpackage.szi
    public final pzi a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        ds.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.szi
    public final pzi b(Class cls, x2a x2aVar) {
        uug uugVar = zsk.g;
        LinkedHashMap linkedHashMap = x2aVar.a;
        String str = (String) linkedHashMap.get(uugVar);
        if (str == null) {
            ds.r("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(bn1.e) == null || linkedHashMap.get(bn1.f) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            ds.r("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(rzi.d);
        boolean zIsAssignableFrom = mz.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? end.a(cls, end.b) : end.a(cls, end.a);
        if (constructorA == null) {
            return this.b.b(cls, x2aVar);
        }
        return (!zIsAssignableFrom || application == null) ? end.b(cls, constructorA, bn1.y(x2aVar)) : end.b(cls, constructorA, application, bn1.y(x2aVar));
    }

    @Override // defpackage.szi
    public final pzi c(kg2 kg2Var, x2a x2aVar) {
        Class clsB = kg2Var.b();
        clsB.getClass();
        return b(clsB, x2aVar);
    }

    public final pzi d(Class cls, String str) {
        ss7 ss7Var = this.d;
        if (ss7Var == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = mz.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? end.a(cls, end.b) : end.a(cls, end.a);
        if (constructorA != null) {
            pq6 pq6Var = this.e;
            pq6Var.getClass();
            umd umdVarD = yg7.D(pq6Var, ss7Var, str, this.c);
            pzi pziVarB = (!zIsAssignableFrom || application == null) ? end.b(cls, constructorA, umdVarD.i()) : end.b(cls, constructorA, application, umdVarD.i());
            pziVarB.a("androidx.lifecycle.savedstate.vm.tag", umdVarD);
            return pziVarB;
        }
        if (application != null) {
            return this.b.a(cls);
        }
        tzi tziVar = tzi.a;
        if (tziVar == null) {
            tziVar = new tzi();
            tzi.a = tziVar;
        }
        return tziVar.a(cls);
    }
}
