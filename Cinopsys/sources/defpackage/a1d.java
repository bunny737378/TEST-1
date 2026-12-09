package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a1d implements ls7 {
    public final /* synthetic */ byte q;
    public final Object t;

    public /* synthetic */ a1d(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                cnd cndVar = (cnd) obj;
                if (cs7Var != cs7.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                ns7Var.h().f(this);
                Bundle bundleO = cndVar.f().o("androidx.savedstate.Restarter");
                if (bundleO != null) {
                    ArrayList<String> stringArrayList = bundleO.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        ds.r("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> clsAsSubclass = Class.forName(str2, false, a1d.class.getClassLoader()).asSubclass(zmd.class);
                            clsAsSubclass.getClass();
                            try {
                                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object objNewInstance = declaredConstructor.newInstance(null);
                                    objNewInstance.getClass();
                                    ((cq7) ((zmd) objNewInstance)).a(cndVar);
                                } catch (Exception e) {
                                    fn2.h(bjb.p("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            fn2.h(lra.p("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                pw2 pw2Var = (pw2) obj;
                if (pw2Var.w == null) {
                    kw2 kw2Var = (kw2) pw2Var.getLastNonConfigurationInstance();
                    if (kw2Var != null) {
                        pw2Var.w = kw2Var.a;
                    }
                    if (pw2Var.w == null) {
                        pw2Var.w = new uzi();
                    }
                }
                pw2Var.q.f(this);
                return;
            default:
                if (cs7Var != cs7.ON_CREATE) {
                    w46.r("Next event must be ON_CREATE, it was ", cs7Var);
                    return;
                } else {
                    ns7Var.h().f(this);
                    ((xmd) obj).b();
                    return;
                }
        }
    }
}
