package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uw2 implements hgc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uw2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.hgc
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new q87("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " was not found.");
                    return null;
                } catch (IllegalAccessException e) {
                    throw new q87(lra.p("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new q87(lra.p("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new q87(bjb.p("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new q87(bjb.p("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) obj;
            default:
                return new ot6((nd5) obj);
        }
    }
}
